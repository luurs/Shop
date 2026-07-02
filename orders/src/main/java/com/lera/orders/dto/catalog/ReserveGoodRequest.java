package com.lera.orders.dto.catalog;

import java.math.BigDecimal;

public record ReserveGoodRequest(
        String externalId,
        BigDecimal stock
) {
}
