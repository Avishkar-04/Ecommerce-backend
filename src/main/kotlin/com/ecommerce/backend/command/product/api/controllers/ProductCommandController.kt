package com.ecommerce.backend.command.product.api.controllers

import com.ecommerce.backend.command.product.api.commands.CreateProductCommand
import com.ecommerce.backend.framework.core.infrastructure.CommandDispatcher
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/products")
class ProductCommandController(
    private val commandDispatcher: CommandDispatcher
) {

    @PostMapping
    fun createProduct(@RequestBody command: CreateProductCommand): ResponseEntity<String> {
        // 1. Generate a unique ID for the new product
        val id = UUID.randomUUID().toString()
        command.id = id

        // 2. Send the command to the Dispatcher (The "Traffic Cop")
        // The dispatcher will find the ProductCommandHandler we wrote in Step 7
        try {
            commandDispatcher.send(command)

            // 3. Return Success with the new ID
            return ResponseEntity(id, HttpStatus.CREATED)

        } catch (e: Exception) {
            // If anything goes wrong (validation, DB error), return 400
            return ResponseEntity(e.message, HttpStatus.BAD_REQUEST)
        }
    }
}
