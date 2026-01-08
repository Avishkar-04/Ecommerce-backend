plugins {
    kotlin("jvm") version "2.1.0"        // Changed to 2.1.0 (Stable Standard for SB 4)
    kotlin("plugin.spring") version "2.1.0"
    id("org.springframework.boot") version "4.0.1"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.ecommerce"
version = "0.0.1-SNAPSHOT"
description = "ecommerce-backend"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // 1. WEB: The correct starter that includes Tomcat Server
    implementation("org.springframework.boot:spring-boot-starter-web")

    // 2. DATA: MongoDB
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

    // 3. SECURITY: Authentication
    implementation("org.springframework.boot:spring-boot-starter-security")

    // 4. UTILS: Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // 5. KOTLIN: Standard Jackson module (com.fasterxml) matches Spring Boot defaults
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // 6. TEST: This single line includes JUnit5, Mockito, and WebTest
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}