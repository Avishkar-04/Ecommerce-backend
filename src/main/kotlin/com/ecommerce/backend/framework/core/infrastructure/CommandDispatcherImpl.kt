package com.ecommerce.backend.framework.core.infrastructure

import com.ecommerce.backend.framework.core.messages.Command
import org.springframework.stereotype.Service
import java.util.HashMap

/**
 * The concrete implementation of the Command Dispatcher.
 * It stores handlers in a Map and executes them when asked.
 */
@Service
class CommandDispatcherImpl : CommandDispatcher {
    // The map that holds the connections: Command -> Function
    private val handlers = HashMap<Class<out Command>, (Command) -> Unit>()

    override fun <T : Command> registerHandler(type: Class<T>, handler: (T) -> Unit) {
        // We suppress the warning because we know 'T' is a Command
        @Suppress("UNCHECKED_CAST")
        val genericHandler = handler as (Command) -> Unit
        handlers[type] = genericHandler
    }

    override fun <T : Command> send(command: T) {
        val handler = handlers[command::class.java]
        if (handler == null) {
            throw RuntimeException("No handler registered for command: ${command::class.java.simpleName}")
        }
        handler(command)
    }
}