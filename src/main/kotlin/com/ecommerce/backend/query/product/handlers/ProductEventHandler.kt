package com.ecommerce.backend.query.product.handlers

import com.ecommerce.backend.query.product.domain.Product
import com.ecommerce.backend.query.product.infrastructure.ProductRepository
import com.ecommerce.backend.shared.events.product.ProductCreatedEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Service

@Service
class ProductEventHandler(
    private val repository: ProductRepository
) {

    // This function runs automatically whenever "ProductCreatedEvent" is published!
    @EventListener
    fun on(event: ProductCreatedEvent) {
        // 1. Convert Event -> Clean Product
        val product = Product(
            id = event.id,
            name = event.name,
            price = event.price,
            sku = event.sku
        )

        // 2. Save to the "products_view" collection
        repository.save(product)
        println("!!! PROJECTION UPDATED: Product saved to Read View !!!")
    }
}