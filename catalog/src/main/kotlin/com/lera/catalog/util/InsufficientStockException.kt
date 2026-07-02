package com.lera.catalog.util

import org.springframework.http.HttpStatus

class InsufficientStockException(externalId: String): ApiException(
    "There is not enough of this item in stock: externalId = $externalId",
    HttpStatus.CONFLICT
) {
}