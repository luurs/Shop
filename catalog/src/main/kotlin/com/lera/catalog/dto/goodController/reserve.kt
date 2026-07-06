package com.lera.catalog.dto.goodController

import java.math.BigDecimal

data class ReserveGoodsRequest(
    val goods: List<ReserveGood>
)

data class ReserveGood(
    val externalId: String,
    val stock: BigDecimal
)