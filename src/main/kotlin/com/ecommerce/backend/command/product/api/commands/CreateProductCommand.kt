package com.ecommerce.backend.command.product.api.commands

import com.ecommerce.backend.framework.core.messages.Command
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank


data class CreateProductCommand(
    @field:NotBlank(message = "Name is required")
    var name: String,

    @field:Min(value = 1, message = "Price must be at least 1")
    var price: Double,

    @field:NotBlank(message = "SKU is required")
    var sku: String
) : Command {
    // We define 'id' here. It is created empty, then the Controller fills it.
    // Because it is not in the constructor (), Jackson won't crash if it's missing in JSON.
    var id: String = ""
}