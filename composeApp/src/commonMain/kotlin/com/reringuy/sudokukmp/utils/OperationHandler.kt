package com.reringuy.sudokukmp.utils

sealed class OperationHandler <out T> {
    data object Waiting : OperationHandler<Nothing>()
    data object Loading : OperationHandler<Nothing>()
    data class Success<T>(val data: T) : OperationHandler<T>()
    data class Error(val message: String) : OperationHandler<Nothing>()
}