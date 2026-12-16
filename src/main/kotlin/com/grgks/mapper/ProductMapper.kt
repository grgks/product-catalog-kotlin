package com.grgks.mapper

import com.grgks.dto.ProductRequestDTO
import com.grgks.dto.ProductResponseDTO
import com.grgks.entity.Product


 fun ProductRequestDTO.toEntity(): Product =
    Product(
        name = name!!,               // non-null: @NotBlank ran before mapping
        description = description!!, // non-null: @NotBlank ran before mapping
        price = price,
        quantity = quantity,
        category = category,
        available = available
        // id, sku, createdAt → defaults (DB / service / @CreationTimestamp)
    )

 fun Product.toResponseDTO() = ProductResponseDTO(
    id = id,
    name = name,
    sku = sku,
    description = description,
    price = price,
    quantity = quantity,
    category = category,
    available = available,
    createdAt = createdAt
 )

