package com.ecommerce.backend.query.product.domain

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

// This is the "Read Model" - a clean view for the user
@Document(collection = "products_view")
data class Product(
    @Id
    var id: String,
    var name: String,
    var price: Double,
    var sku: String
)