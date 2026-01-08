package com.ecommerce.backend.framework.core.events

import java.time.Instant

/**
 * FIXED: Changed to Interface.
 * This removes the constructor complexity causing the MongoDB error.
 */
interface BaseEvent {
    val id: String
    var version: Int
    val timestamp: Instant
}