package com.ecommerce.backend.framework.core.repository

import com.ecommerce.backend.framework.core.events.EventModel
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface EventStoreRepository : MongoRepository<EventModel, String> {
    // We must explicitly define this method for Spring to implement it!
    fun findByAggregateIdentifier(aggregateIdentifier: String): List<EventModel>
}