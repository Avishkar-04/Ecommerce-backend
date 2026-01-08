package com.ecommerce.backend.framework.core.domain

import com.ecommerce.backend.framework.core.events.BaseEvent
import java.util.logging.Logger

/**
 * The base class for all Aggregate Roots (Entities).
 * It manages the lifecycle of events (applying them and keeping a list of new changes).
 */
abstract class AggregateRoot {
    var id: String = ""
    var version: Int = -1

    // Holds the list of new events that haven't been saved to MongoDB yet
    private val changes = mutableListOf<BaseEvent>()
    private val logger = Logger.getLogger(AggregateRoot::class.java.name)

    /**
     * Call this method whenever you change the state of the aggregate.
     * It adds the event to the 'changes' list and applies it to the local state.
     */
    protected fun applyChange(event: BaseEvent, isNewEvent: Boolean = true) {
        if (isNewEvent) {
            changes.add(event)
        }

        // This magic looks for a method named "apply" in the child class (e.g., ProductAggregate)
        // that matches the event type, and runs it.
        try {
            val method = this.javaClass.getDeclaredMethod("apply", event.javaClass)
            method.isAccessible = true
            method.invoke(this, event)
        } catch (e: NoSuchMethodException) {
            // It is okay if no apply method exists for this event
            logger.warning("No apply method found for event: ${event.javaClass.simpleName}")
        } catch (e: Exception) {
            logger.severe("Error applying event: ${e.message}")
        }
    }

    fun getUncommittedChanges(): List<BaseEvent> {
        return changes
    }

    fun markChangesAsCommitted() {
        changes.clear()
    }
}