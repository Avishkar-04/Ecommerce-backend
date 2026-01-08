package com.ecommerce.backend.framework.core.infrastructure

import com.ecommerce.backend.framework.core.messages.Command

/**
 * The bus that routes commands to their specific handlers.
 */
interface CommandDispatcher {
    fun <T : Command> registerHandler(type: Class<T>, handler: (T) -> Unit)
    fun <T : Command> send(command: T)
}