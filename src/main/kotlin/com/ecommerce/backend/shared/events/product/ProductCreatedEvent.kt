package com.ecommerce.backend.shared.events.product

import com.ecommerce.backend.framework.core.events.BaseEvent
import java.time.Instant

/**
 * FIXED: Implements the Interface.
 * Simple, clean data class that MongoDB can save without errors.
 */
data class ProductCreatedEvent(
    // These override the Interface properties
    override val id: String = "",
    override var version: Int = 0,
    override val timestamp: Instant = Instant.now(),

    // These are our specific payload fields
    val name: String = "",
    val price: Double = 0.0,
    val sku: String = ""
) : BaseEvent