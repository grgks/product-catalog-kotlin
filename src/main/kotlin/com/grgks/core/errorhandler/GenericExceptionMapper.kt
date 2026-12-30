package com.grgks.core.errorhandler

import com.grgks.dto.ResponseMessageDTO
import jakarta.ws.rs.WebApplicationException
import jakarta.ws.rs.core.Response
import jakarta.ws.rs.ext.ExceptionMapper
import jakarta.ws.rs.ext.Provider
import org.jboss.logging.Logger

@Provider
class GenericExceptionMapper : ExceptionMapper<Exception> { // catches everything no other mapper handles

    override fun toResponse(e: Exception): Response {

        // Quarkus's own HTTP errors (404 unknown URL, 405, 400 bad JSON) already carry the right response
        if (e is WebApplicationException) {
            return e.response
        }

        // Full error only in the server log, never to the client
        log.error("Unexpected error", e)

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR) // 500
            .entity(ResponseMessageDTO.error("Unexpected error"))     // generic: no internals leaked
            .build()
    }

    companion object {
        private val log = Logger.getLogger(GenericExceptionMapper::class.java)
    }
}