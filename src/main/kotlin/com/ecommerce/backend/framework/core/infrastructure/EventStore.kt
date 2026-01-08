package com.ecommerce.backend.framework.core.infrastructure

import com.ecommerce.backend.framework.core.events.BaseEvent
import com.ecommerce.backend.framework.core.events.EventModel
import com.ecommerce.backend.framework.core.repository.EventStoreRepository
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class EventStore(
    private val repository: EventStoreRepository,
    private val publisher: ApplicationEventPublisher
) {

    fun saveEvents(aggregateId: String, events: List<BaseEvent>, expectedVersion: Int) {
        val eventStream = repository.findByAggregateIdentifier(aggregateId)

        // Optimistic Concurrency Check
        if (expectedVersion != -1 && eventStream.isNotEmpty() && eventStream.last().version != expectedVersion) {
            throw RuntimeException("Concurrency Exception")
        }

        var version = expectedVersion

        for (event in events) {
            version++
            val eventModel = EventModel(
                timestamp = Instant.now(),
                aggregateIdentifier = aggregateId,
                aggregateType = "ProductAggregate",
                version = version,
                eventType = event::class.simpleName ?: "Unknown",
                eventData = event
            )

            // 1. Save to MongoDB
            repository.save(eventModel)

            // 2. Publish to the Read Side
            publisher.publishEvent(event)
        }
    }

    fun getEvents(aggregateId: String): List<BaseEvent> {
        return repository.findByAggregateIdentifier(aggregateId).map { it.eventData }
    }
}