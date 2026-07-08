package com.lera.catalog.dto.goodController

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal

data class GetGoodResponse(
    @field:Schema(description = "Название товара")
    val name: String,
    @field:Schema(description = "Описнаие товара")
    val description: String,
    @field:Schema(description = "Цена товара")
    val price: BigDecimal,
    @field:Schema(description = "Идентификатор товара")
    val externalId: String,
    @field:Schema(description = "Количество товаров")
    val stock: BigDecimal
) {}