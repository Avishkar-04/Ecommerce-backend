// THIS LINE IS CRITICAL: It must match your folder structure exactly
package com.ecommerce.backend.framework.core.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        // This print statement will prove the file is loading in your console logs
        println("!!! SECURITY CONFIG LOADED - CSRF DISABLED !!!")

        http
            // 1. Disable CSRF (This fixes the 403 error for POST requests)
            .csrf { it.disable() }

            // 2. Allow Basic Auth (User/Password)
            .httpBasic { }

            // 3. Allow ALL requests (Fixes access issues)
            .authorizeHttpRequests { auth ->
                auth.anyRequest().permitAll()
            }

        return http.build()
    }
}