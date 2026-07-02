package com.lera.catalog.validator

import com.lera.catalog.util.StockInvalidateException
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class CatalogValidator {

    fun validateStock(stock: BigDecimal) {
        if (stock < BigDecimal.ZERO) {
            throw StockInvalidateException()
        }
    }
}