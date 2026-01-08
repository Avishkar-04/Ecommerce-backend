package com.ecommerce.backend.command.product

import com.ecommerce.backend.command.product.api.commands.CreateProductCommand
import com.ecommerce.backend.framework.core.domain.AggregateRoot
import com.ecommerce.backend.shared.events.product.ProductCreatedEvent

/**
 * The "Brain" of the product.
 * It handles commands (Create/Update) and applies events (State Changes).
 */
class ProductAggregate : AggregateRoot {

    // --- STATE VARIABLES ---
    private var active: Boolean = false
    private var price: Double = 0.0

    // --- 1. REQUIRED EMPTY CONSTRUCTOR ---
    // Needed by Mongo/Reflection to rebuild the object
    constructor()

    // --- 2. COMMAND HANDLER (The Decision) ---
    // User says: "Create this product!"
    constructor(command: CreateProductCommand) {
        val event = ProductCreatedEvent(
            id = command.id,
            name = command.name,
            price = command.price,
            sku = command.sku
            // version & timestamp use their default values automatically
        )

        this.applyChange(event, true)
    }

    // --- 3. EVENT APPLIER (The State Change) ---
    // System says: "This event happened. Update your variables."
    fun apply(event: ProductCreatedEvent) {
        this.id = event.id
        this.active = true
        this.price = event.price
    }
}