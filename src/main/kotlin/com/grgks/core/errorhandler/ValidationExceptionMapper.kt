package com.grgks.core.errorhandler

import com.grgks.dto.ResponseMessageDTO
import jakarta.validation.ConstraintViolationException
import jakarta.ws.rs.core.Response
import jakarta.ws.rs.ext.ExceptionMapper
import jakarta.ws.rs.ext.Provider

@Provider // Quarkus discovers and registers this mapper automatically
class ValidationExceptionMapper : ExceptionMapper<ConstraintViolationException> { // thrown when @Valid fails

    override fun toResponse(e: ConstraintViolationException): Response {

        // One entry per invalid field: "name" -> "Product name is required"
        val errors = e.constraintViolations.associate { violation ->
            // "createProduct.dto.name" -> keep only "name"
            violation.propertyPath.toString().substringAfterLast('.') to violation.message
        }

        return Response.status(Response.Status.BAD_REQUEST) // 400
            .entity(ResponseMessageDTO.validationError(errors))
            .build()
    }
}