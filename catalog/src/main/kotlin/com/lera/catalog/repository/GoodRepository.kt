package com.lera.catalog.repository

import com.lera.catalog.model.GoodEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jdbc.repository.query.Modifying
import org.springframework.data.jdbc.repository.query.Query
import org.springframework.data.repository.ListCrudRepository
import org.springframework.data.repository.ListPagingAndSortingRepository
import org.springframework.data.repository.query.Param
import java.math.BigDecimal

interface GoodRepository :
    ListCrudRepository<GoodEntity, Long>,
    ListPagingAndSortingRepository<GoodEntity, Long> {

    @Query("SELECT * FROM good WHERE external_id = :externalId AND deleted = 'false'")
    fun findByExternalId(externalId: String): GoodEntity?

    @Query("SELECT * FROM good WHERE external_id IN (:externalIds) AND deleted = 'false'")
    fun findByExternalIdIn(externalIds: List<String>): List<GoodEntity>

    fun findAllByDeleted(deleted: Boolean, pageable: Pageable): Page<GoodEntity>

    @Modifying
    @Query("UPDATE good SET stock = stock - :stock WHERE external_id = :externalId AND stock >= :stock")
    fun reserveGood(@Param("externalId") externalId: String, @Param("stock") stock: BigDecimal): Int
}
