package com.nikola.web3ednevnikbackend.dto.payments;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public interface PlakjanjeProjection {
    UUID getId();
    String getStatus();
    String getTxHash();
    LocalDateTime getPlatenoNa();
    BigDecimal getIznos();
}