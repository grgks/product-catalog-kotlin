package com.grgks.core.errorhandler

import com.grgks.core.exception.AppGenericException
import com.grgks.dto.ResponseMessageDTO
import jakarta.ws.rs.core.Response
import jakarta.ws.rs.ext.ExceptionMapper
import jakarta.ws.rs.ext.Provider

@Provider // Quarkus discovers and registers this mapper automatically
class AppGenericExceptionMapper : ExceptionMapper<AppGenericException> { // catches the parent → every subclass too

    override fun toResponse(e: AppGenericException): Response =
        Response.status(e.httpStatus()) // polymorphism: 404 / 409 / 500 depending on the real exception
            .entity(ResponseMessageDTO.error(e.message ?: "Unexpected error")) // message is String? (comes from Java)
            .build()
}