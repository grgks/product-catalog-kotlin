package com.grgks.core.exception

class ProductAlreadyExistsException(message: String) :
    AppGenericException(code = DEFAULT_CODE, message = message){

    companion object {
        private const val DEFAULT_CODE = "NotFound"
    }
}
