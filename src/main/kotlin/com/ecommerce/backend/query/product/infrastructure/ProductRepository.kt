package com.ecommerce.backend.query.product.infrastructure

import com.ecommerce.backend.query.product.domain.Product
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductRepository : MongoRepository<Product, String>