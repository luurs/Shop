package com.lera.orders.dto.catalog;

import java.math.BigDecimal;
import java.util.List;

public record ReserveGoodsRequest(
        List<ReserveGood> goods
) {
    public record ReserveGood(
            String externalId,
            BigDecimal stock
    ) {}
}
