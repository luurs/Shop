package com.lera.catalog.dto.goodController

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal

data class GetGoodsListRequest(
    @field:Schema(description = "Список идентификаторов товаров")
    val externalIds: List<String>
)

data class GetGoodsListResponse(val goods: List<GoodDto>) {
    data class GoodDto(
        @field:Schema(description = "Внутренний идентификатор товара")
        val id: Long,
        @field:Schema(description = "Название товара")
        val name: String,
        @field:Schema(description = "Описание товара")
        val description: String,
        @field:Schema(description = "Цена товара")
        val price: BigDecimal,
        @field:Schema(description = "Идентификатор товара")
        val externalId: String,
        @field:Schema(description = "Количество товаров")
        val stock: BigDecimal
    )
}