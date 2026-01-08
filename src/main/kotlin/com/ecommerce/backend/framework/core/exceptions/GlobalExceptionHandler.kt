package com.ecommerce.backend.framework.core.exceptions

import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleJsonErrors(ex: HttpMessageNotReadableException): ResponseEntity<String> {
        // 1. Print the REAL error to your IntelliJ Console
        println("!!! JSON ERROR FOUND !!!")
        ex.printStackTrace()

        // 2. Return the error to Postman so you can see it
        return ResponseEntity.badRequest().body("JSON PARSING ERROR: ${ex.message}")
    }
}