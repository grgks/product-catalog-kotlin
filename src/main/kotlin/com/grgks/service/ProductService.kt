package com.grgks.service

import com.grgks.core.exception.ProductAlreadyExistsException
import com.grgks.core.exception.ProductNotFoundException
import com.grgks.dto.ProductRequestDTO
import com.grgks.dto.ProductResponseDTO
import com.grgks.enums.Category
import com.grgks.mapper.toEntity
import com.grgks.mapper.toResponseDTO
import com.grgks.repository.ProductRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional
import java.util.UUID

@ApplicationScoped
class ProductService(private val productRepository: ProductRepository) {

    @Transactional
    fun createProduct(dto: ProductRequestDTO): ProductResponseDTO {

        if (productRepository.existsByName(dto.name!!)) {
            throw ProductAlreadyExistsException("Product with name: ${dto.name} already exists")
        }

        val product = dto.toEntity()
        product.sku = UUID.randomUUID().toString().take(6)
        product.available = dto.available ?: false

        productRepository.persist(product)
        return product.toResponseDTO()
    }

    fun getProductById(id: Long): ProductResponseDTO {

        return productRepository.findById(id)?.toResponseDTO()
            ?: throw ProductNotFoundException("Product with id: ${id} not found")
    }

    fun searchProduct(
        name: String?,
        category: Category?,
        available: Boolean?,
        sku: String?
    ): List<ProductResponseDTO> {
        return productRepository.searchProducts(name, category, available, sku).map { it.toResponseDTO() }
    }


    @Transactional
    fun updateProduct(id: Long, dto: ProductRequestDTO): ProductResponseDTO {

        val existingProduct =
            productRepository.findById(id) ?: throw ProductNotFoundException("Product with id: $id not found")

        if (productRepository.existsByName(dto.name!!) && existingProduct.name != dto.name) {
            throw ProductAlreadyExistsException("Product with name ${dto.name} already exists")
        }

        existingProduct.name = dto.name!!
        existingProduct.description = dto.description!!
        existingProduct.price = dto.price
        existingProduct.quantity = dto.quantity
        existingProduct.category = dto.category
        existingProduct.available = dto.available ?: existingProduct.available

        return existingProduct.toResponseDTO()
    }

    @Transactional
    fun deleteProduct(id: Long) {

        if (!productRepository.deleteById(id)) {
            throw ProductNotFoundException("Product with id: ${id} not found")
        }
    }

}