package com.grgks.dto

import com.grgks.enums.Category
import jakarta.validation.constraints.Digits
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size
import java.math.BigDecimal

data class ProductRequestDTO(

   @field:NotBlank(message = "Product name is required")
   val name: String? = null,

   @field:Size(min = 3 , max = 3000, message = "Description must be between 3 - 3000 characters")
   @field:NotBlank(message = "Product description is required")
   val description: String? = null,

   @field:NotNull(message = "Product price is required")
   @field:Positive(message = "Price must be greater than zero")
   @field:Digits(integer = 8, fraction = 2,
       message = "Price supports up to 2 decimal digits")
   val price: BigDecimal? = null,

   @field:NotNull(message = "Quantity is required")
    val quantity: Long? = null,

   @field:NotNull(message = "Category is required")
    val category: Category? = null,

    val available: Boolean? = null

)
