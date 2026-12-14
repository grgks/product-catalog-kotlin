package com.grgks.dto

data class ResponseMessageDTO(

    val status: String,
    val message: String,
    val errors: Map<String, String>? = null
) {
    companion object {
        fun error(message: String) = ResponseMessageDTO("error", message)

        fun success(message: String) = ResponseMessageDTO("success", message)

        fun validationError(errors: Map<String, String>) = ResponseMessageDTO("error", "Validation failed", errors)
    }
}

