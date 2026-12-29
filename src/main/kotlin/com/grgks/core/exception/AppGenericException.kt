package com.grgks.core.exception

open class AppGenericException(
    val code: String,
    message: String
) : RuntimeException(message){
    open fun httpStatus(): Int = 500
}