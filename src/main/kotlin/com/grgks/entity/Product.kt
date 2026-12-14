package com.grgks.entity

import com.grgks.enums.Category
import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "product")
class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "name", nullable = false)
    var name: String = "",

    @Column(name = "SKU", unique = true, nullable = false)
    var sku: String = "",

    @Column(name = "description", nullable = false, length = 3000)
    var description: String = "",

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    var price: BigDecimal? = null,

    @Column(name = "quantity", nullable = false)
    var quantity: Long? = null,

    @Enumerated(EnumType.STRING) @Column(name = "category", nullable = false, length = 20)
    var category: Category? = null,

    @Column(name = "available")
    var available: Boolean? = null,

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    var createdAt: LocalDateTime? = null


)