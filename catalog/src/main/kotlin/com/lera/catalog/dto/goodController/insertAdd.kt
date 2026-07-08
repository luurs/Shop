package com.lera.catalog.dto.goodController

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal

data class CreateGoodRequest(
    @field:Schema(description = "Название товара", example = "apple")
    val name: String,
    @field:Schema(description = "Описание товара", example = "tasty apple")
    val description: String,
    @field:Schema(description = "Цена товара", example = "120.00")
    val price: BigDecimal,
    @field:Schema(description = "Идентификатор товара", example = "A33LE")
    val externalId: String,
    @field:Schema(description = "Количество товаров", example = "3.00")
    val stock: BigDecimal
)

data class CreateGoodResponse(
    @field:Schema(description = "Внутренний идентификатор товара", example = "1")
    val id: Long
)