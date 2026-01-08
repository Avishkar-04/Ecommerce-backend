package com.ecommerce.backend.command.product

import com.ecommerce.backend.command.product.api.commands.CreateProductCommand
import com.ecommerce.backend.framework.core.infrastructure.CommandDispatcher
import com.ecommerce.backend.framework.core.infrastructure.EventStore
import jakarta.annotation.PostConstruct
import org.springframework.stereotype.Service

@Service
class ProductCommandHandler(
    private val commandDispatcher: CommandDispatcher,
    private val eventStore: EventStore
) {

    @PostConstruct
    fun registerHandlers() {
        // Tell the "Traffic Cop" that WE handle the CreateProductCommand
        commandDispatcher.registerHandler(CreateProductCommand::class.java, ::handleCreateProduct)
    }

    private fun handleCreateProduct(command: CreateProductCommand) {
        // 1. Create the Aggregate (This runs the logic & creates the event)
        val aggregate = ProductAggregate(command)

        // 2. Save the resulting events to MongoDB
        // Expected Version is -1 because it's a brand new stream
        eventStore.saveEvents(aggregate.id, aggregate.getUncommittedChanges(), -1)

        // 3. Clear the changes (we just saved them)
        aggregate.markChangesAsCommitted()
    }
}
