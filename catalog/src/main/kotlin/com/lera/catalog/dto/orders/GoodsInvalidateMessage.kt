package com.lera.catalog.dto.orders

import io.swagger.v3.oas.annotations.media.Schema

data class GoodsInvalidateMessage(
    @field:Schema(description = "Список идентификаторов товаров (id, externalId) для инвалидации кэша")
    val goods: List<GoodsItem>
)
