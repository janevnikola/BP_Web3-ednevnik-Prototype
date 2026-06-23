package com.nikola.web3ednevnikbackend.config.web3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

@Configuration
public class Web3Config {
    @Value("${infura.url}")
    private String infuraUrl;

    @Bean
    public Web3j Web3Config() {
        return Web3j.build(new HttpService(infuraUrl));
    }
}
