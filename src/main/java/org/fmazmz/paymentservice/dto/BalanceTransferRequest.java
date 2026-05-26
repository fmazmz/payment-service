package org.fmazmz.paymentservice.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record BalanceTransferRequest(
        UUID senderId,
        UUID receiverId,
        BigDecimal amount
) {
}
