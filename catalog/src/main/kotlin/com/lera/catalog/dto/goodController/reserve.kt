package com.lera.catalog.dto.goodController

import java.math.BigDecimal

data class ReserveGoodRequest(
    val externalId: String,
    val stock: BigDecimal
)