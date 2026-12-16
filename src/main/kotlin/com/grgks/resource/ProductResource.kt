package com.grgks.resource

import com.grgks.dto.ProductRequestDTO
import com.grgks.dto.ProductResponseDTO
import com.grgks.dto.ResponseMessageDTO
import com.grgks.enums.Category
import com.grgks.service.ProductService
import jakarta.validation.Valid
import jakarta.ws.rs.*
import org.jboss.resteasy.reactive.RestResponse

@Path("/api/products")
class ProductResource(private val productService: ProductService) {

    @POST
    fun createProduct(@Valid dto: ProductRequestDTO): RestResponse<ProductResponseDTO> =
        RestResponse.status(RestResponse.Status.CREATED, productService.createProduct(dto))


    @GET
    @Path("/{id}")
    fun getProductById(@PathParam("id") id: Long): RestResponse<ProductResponseDTO> =
        RestResponse.status(RestResponse.Status.OK, productService.getProductById(id))


    @GET
    fun searchProducts(
        @QueryParam("search") name: String?,
        @QueryParam("category") category: Category?,
        @QueryParam("available") available: Boolean?,
        @QueryParam("sku") sku: String?
    ): RestResponse<List<ProductResponseDTO>> =
        RestResponse.status(RestResponse.Status.OK, productService.searchProduct(name, category, available, sku))

    @PUT
    @Path("/{id}")
    fun updateProduct(
        @PathParam("id") id: Long,
        @Valid dto: ProductRequestDTO
    ): RestResponse<ProductResponseDTO> =
        RestResponse.status(RestResponse.Status.OK, productService.updateProduct(id, dto))


    @DELETE
    @Path("/{id}")
    fun deleteProduct(@PathParam("id") id: Long): RestResponse<ResponseMessageDTO> {

        productService.deleteProduct(id) // throws ProductNotFoundException if the id does not exist
        return RestResponse.status(RestResponse.Status.OK,ResponseMessageDTO.success("Product deleted successfully with id: $id")
        )
    }
}