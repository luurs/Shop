package com.lera.catalog.dto.goodController

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal

data class ReserveGoodsRequest(
    @field:Schema(description = "Список товаров для резерва (externalId, stock)")
    val goods: List<ReserveGood>
)

data class ReserveGood(
    @field:Schema(description = "Идентификатор товара")
    val externalId: String,
    @field:Schema(description = "Количество товаров")
    val stock: BigDecimal
)