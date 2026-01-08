package com.ecommerce.backend.framework.core.events

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document(collection = "event_store")
data class EventModel(
    @Id
    var id: String? = null,
    var timestamp: Instant,
    var aggregateIdentifier: String,
    var aggregateType: String,
    var version: Int, // <--- This was the missing field causing the error!
    var eventType: String,
    var eventData: BaseEvent
)