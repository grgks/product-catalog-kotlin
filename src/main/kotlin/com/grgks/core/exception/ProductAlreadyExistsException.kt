package com.grgks.core.exception

class ProductAlreadyExistsException(message: String) :
    AppGenericException(code = DEFAULT_CODE, message = message) {
    override fun httpStatus(): Int = 409

    companion object {
        private const val DEFAULT_CODE = "ProductAlreadyExists"
    }
}
