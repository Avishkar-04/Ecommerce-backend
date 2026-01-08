package com.ecommerce.backend.framework.core.messages

/**
 * Base interface for any message in the system.
 */
interface Message

/**
 * Commands represent an INTENT to change something.
 * e.g., "CreateProduct", "UpdateStock".
 */
interface Command : Message

/**
 * Queries represent a request for INFORMATION.
 * e.g., "GetProductById".
 */
interface Query : Message