package com.lera.catalog.dto.orders

import io.swagger.v3.oas.annotations.media.Schema

data class GoodsItem(
    @field:Schema(description = "Внутренний идентификатор товара")
    val id: Long,
    @field:Schema(description = "Идентификатор товара")
    val externalId: String
)
