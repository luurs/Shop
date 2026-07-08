package com.lera.catalog.dto.goodController

import io.swagger.v3.oas.annotations.media.Schema

data class PageableGetGoodsListResponse(
    @field:Schema(description = "Количество элементов на странице")
    val content: List<GetGoodResponse>,
    @field:Schema(description = "Количество элементов во всей выборке")
    val totalElements: Long,
    @field:Schema(description = "Количество страниц")
    val totalPages: Int,
    @field:Schema(description = "Номер страницы пришедшей в ответе")
    val currentPage: Int
)