package com.grgks.core.exception

class ProductNotFoundException(message: String) :
    AppGenericException(code = DEFAULT_CODE, message = message) {

    override fun httpStatus(): Int = 404

    companion object {
        private const val DEFAULT_CODE = "NotFound"
    }
}