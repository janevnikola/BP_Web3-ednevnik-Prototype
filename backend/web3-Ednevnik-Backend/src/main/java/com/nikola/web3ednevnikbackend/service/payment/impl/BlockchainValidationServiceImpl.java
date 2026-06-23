package com.nikola.web3ednevnikbackend.service.payment.impl;

import com.nikola.web3ednevnikbackend.service.payment.BlockchainValidationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.EthBlockNumber;
import org.web3j.protocol.core.methods.response.EthGetTransactionReceipt;
import org.web3j.protocol.core.methods.response.EthTransaction;
import org.web3j.protocol.core.methods.response.Transaction;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.utils.Convert;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class BlockchainValidationServiceImpl implements BlockchainValidationService {

    public static final int MIN_CONFIRMATIONS = 3;

    private final Web3j web3j;

    @Value("${wallet.receiver}")
    private String receiverWallet;


    @Override
    public boolean transactionExists(String txHash) {

        try {

            EthTransaction response = web3j.ethGetTransactionByHash(txHash).send();

            return response.getTransaction().isPresent();

        } catch (Exception e) {

            log.error(
                    "Error checking if transaction exists: {}",
                    txHash,
                    e
            );

            return false;
        }
    }


    @Override
    public boolean isTransactionSuccessful(String txHash) {

        try {

            EthGetTransactionReceipt receiptResponse =
                    web3j.ethGetTransactionReceipt(txHash)
                            .send();

            Optional<TransactionReceipt> receiptOpt =
                    receiptResponse.getTransactionReceipt();

            // pending transaction
            if (receiptOpt.isEmpty()) {

                log.warn(
                        "Transaction {} still pending",
                        txHash
                );

                return false;
            }

            TransactionReceipt receipt =
                    receiptOpt.get();

            return receipt.isStatusOK();

        } catch (Exception e) {

            log.error(
                    "Could not validate tx success for {}",
                    txHash,
                    e
            );

            return false;
        }
    }


    public boolean amountMatches(
            BigDecimal expected,
            BigDecimal actual
    ) {

        BigDecimal tolerance =
                new BigDecimal("0.00001");

        return expected.subtract(actual)
                .abs()
                .compareTo(tolerance) <= 0;
    }

    @Override
    public boolean validateTransaction(
            String txHash,
            BigDecimal expectedAmountEth,
            String expectedSenderWallet
    ) {

        try {

            // 1. Get transaction
            EthTransaction txResponse =
                    web3j.ethGetTransactionByHash(txHash)
                            .send();

            Optional<Transaction> txOptional =
                    txResponse.getTransaction();

            if (txOptional.isEmpty()) {

                log.warn(
                        "Transaction {} not found",
                        txHash
                );

                return false;
            }

            Transaction tx =
                    txOptional.get();

            // 2. Validate sender
            String fromAddress =
                    tx.getFrom();

            if (fromAddress == null ||
                    !expectedSenderWallet
                            .equalsIgnoreCase(fromAddress)) {

                log.warn(
                        "Wrong sender. Expected {} got {}",
                        expectedSenderWallet,
                        fromAddress
                );

                return false;
            }

            // 3. Validate receiver
            String toAddress =
                    tx.getTo();

            if (toAddress == null) {

                log.warn(
                        "Missing receiver address"
                );

                return false;
            }

            if (!receiverWallet
                    .equalsIgnoreCase(toAddress)) {

                log.warn(
                        "Wrong receiver. Expected {} got {}",
                        receiverWallet,
                        toAddress
                );

                return false;
            }

            // 4. Validate amount
            BigDecimal actualAmountEth =
                    Convert.fromWei(
                            tx.getValue().toString(),
                            Convert.Unit.ETHER
                    );

            if (!amountMatches(
                    expectedAmountEth,
                    actualAmountEth
            )) {

                log.warn(
                        "Amount mismatch. Expected {} ETH got {} ETH",
                        expectedAmountEth,
                        actualAmountEth
                );

                return false;
            }

            // 5. Get receipt (tx mined)
            EthGetTransactionReceipt receiptResponse =
                    web3j.ethGetTransactionReceipt(txHash)
                            .send();

            Optional<TransactionReceipt> receiptOpt =
                    receiptResponse.getTransactionReceipt();

            // pending tx
            if (receiptOpt.isEmpty()) {

                log.warn(
                        "Tx {} still pending",
                        txHash
                );

                return false;
            }

            TransactionReceipt receipt =
                    receiptOpt.get();

            // reverted tx
            if (!receipt.isStatusOK()) {

                log.warn(
                        "Tx {} reverted on-chain",
                        txHash
                );

                return false;
            }

            // 6. Confirmations
            int confirmations =
                    getConfirmations(txHash);

            if (confirmations < MIN_CONFIRMATIONS) {

                log.warn(
                        "Only {} confirmations for tx {}",
                        confirmations,
                        txHash
                );

                return false;
            }

            log.info(
                    "Tx {} validated successfully ({} confirmations)",
                    txHash,
                    confirmations
            );

            return true;

        } catch (Exception e) {

            log.error(
                    "Transaction validation failed for tx {}",
                    txHash,
                    e
            );

            return false;
        }
    }


    @Override
    public int getConfirmations(String txHash) {

        try {

            EthGetTransactionReceipt receiptResponse =
                    web3j.ethGetTransactionReceipt(txHash)
                            .send();

            Optional<TransactionReceipt> receiptOpt =
                    receiptResponse.getTransactionReceipt();

            if (receiptOpt.isEmpty()) {
                return 0;
            }

            TransactionReceipt receipt =
                    receiptOpt.get();

            BigInteger txBlock =
                    receipt.getBlockNumber();

            EthBlockNumber latestBlockResponse =
                    web3j.ethBlockNumber()
                            .send();

            BigInteger latestBlock =
                    latestBlockResponse.getBlockNumber();

            return latestBlock
                    .subtract(txBlock)
                    .intValue() + 1;

        } catch (Exception e) {

            log.error(
                    "Could not fetch confirmations for tx {}",
                    txHash,
                    e
            );

            return 0;
        }
    }
}