package com.lera.catalog.controller

import com.lera.catalog.dto.goodController.CreateGoodRequest
import com.lera.catalog.dto.goodController.CreateGoodResponse
import com.lera.catalog.dto.goodController.GetGoodResponse
import com.lera.catalog.dto.goodController.GetGoodsListRequest
import com.lera.catalog.dto.goodController.GetGoodsListResponse
import com.lera.catalog.dto.goodController.PageableGetGoodsListResponse
import com.lera.catalog.dto.goodController.ReserveGoodsRequest
import com.lera.catalog.dto.goodController.UpdateGoodRequest
import com.lera.catalog.service.GoodService
import io.swagger.v3.oas.annotations.Operation
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/goods")
class GoodController(
    val goodService: GoodService
) {

    @Operation(
        summary = "Добавить товар",
        description = "Добавляет новый товар в каталог или изменяем если такой уже существует"
    )
    @PostMapping("/createGood")
    fun addGood(@RequestBody request: CreateGoodRequest): CreateGoodResponse {
        val addedGood =
            goodService.add(request.name, request.description, request.price, request.externalId, request.stock)
        return CreateGoodResponse(addedGood.id!!)
    }

    @Operation(
        summary = "Получить список товаров",
        description = "Получаем товары по списку externalIds"
    )
    @PostMapping("/getGoodsList")
    fun getGoodsList(@RequestBody request: GetGoodsListRequest): GetGoodsListResponse {
        return goodService.findByExternalId(request.externalIds)
    }

    @Operation(
        summary = "Получить товар",
        description = "Получаем товар по externalId"
    )
    @GetMapping("/{externalId}")
    fun getGood(@PathVariable externalId: String): GetGoodResponse {
        return goodService.findByExternalId(externalId)
    }

    @Operation(
        summary = "Изменить товар",
        description = "Изменяем у товара externalId его: имя, описание, цену, остаток на складе"
    )
    @PutMapping("/{externalId}")
    fun updateGood(@PathVariable externalId: String, @RequestBody request: UpdateGoodRequest) {
        goodService.update(externalId, request.name, request.description, request.price, request.stock)
    }

    @Operation(
        summary = "Удалить товар",
        description = "Мягкое удаление товара в БД, меняем флаг deleted = true"
    )
    @DeleteMapping("/{externalId}")
    fun softDeleteGood(@PathVariable externalId: String) {
        goodService.delete(externalId)
    }

    @Operation(
        summary = "Получить список всех товаров",
        description = "Получаем список всех товаров с учетом пагинации и фильтрации по флагу deleted"
    )
    @GetMapping
    fun getAllGoodsList(
        pageable: Pageable,
        @RequestParam(required = false, defaultValue = "false") deleted: Boolean
    ): PageableGetGoodsListResponse {
        return goodService.getGoods(pageable, deleted)
    }

    @Operation(
        summary = "Резерв товаров",
        description = "Списываем со склада указанное кол-во товаров если столько имеется"
    )
    @PostMapping("/reserve")
    fun reserve(@RequestBody request: ReserveGoodsRequest) {
        goodService.reserveGoods(request.goods)
    }
}
