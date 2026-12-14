package com.grgks.repository

import com.grgks.entity.Product
import io.quarkus.hibernate.orm.panache.kotlin.PanacheRepository
import jakarta.enterprise.context.ApplicationScoped
import com.grgks.enums.Category
import io.quarkus.panache.common.Parameters

@ApplicationScoped
class ProductRepository : PanacheRepository<Product>{



    fun searchProducts(
        name: String?,
        category: Category?,
        available: Boolean?,
        sku: String?
    ): List<Product> = list(
        // μόνο το WHERE κομμάτι, ίδιο IS NULL OR pattern με τη Java
        "(:name is null or lower(name) like lower(concat('%', :name, '%'))) and " +
                "(:category is null or category = :category) and " +
                "(:available is null or available = :available) and " +
                "(:sku is null or sku = :sku)",
        Parameters.with("name", name)
            .and("category", category)
            .and("available", available)
            .and("sku", sku)
    )

    fun existsByName(name: String) : Boolean =
        count("name", name) > 0
}