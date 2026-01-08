package com.ecommerce.backend.framework.core.infrastructure

import com.ecommerce.backend.framework.core.messages.Query
import org.springframework.stereotype.Service
import java.util.HashMap

@Service
class QueryDispatcherImpl : QueryDispatcher {
    private val handlers = HashMap<Class<out Query>, (Query) -> Any>()

    override fun <Q : Query, R> registerHandler(type: Class<Q>, handler: (Q) -> R) {
        @Suppress("UNCHECKED_CAST")
        val genericHandler = handler as (Query) -> Any
        handlers[type] = genericHandler
    }

    override fun <Q : Query, R> send(query: Q): R {
        val handler = handlers[query::class.java]
            ?: throw RuntimeException("No handler registered for query: ${query::class.java.simpleName}")

        @Suppress("UNCHECKED_CAST")
        return handler(query) as R
    }
}