package com.ecommerce.backend.framework.core.infrastructure

import com.ecommerce.backend.framework.core.messages.Query

interface QueryDispatcher {
    fun <Q : Query, R> registerHandler(type: Class<Q>, handler: (Q) -> R)
    fun <Q : Query, R> send(query: Q): R
}