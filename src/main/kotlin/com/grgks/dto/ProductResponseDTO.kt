package com.grgks.dto

import com.grgks.enums.Category
import java.math.BigDecimal
import java.time.LocalDateTime

data class ProductResponseDTO(

val id: Long?,
val name: String,
val sku: String,
val description: String,
val price: BigDecimal?,
val quantity: Long?,
val category: Category?,
val available: Boolean?,
val createdAt: LocalDateTime?
)
