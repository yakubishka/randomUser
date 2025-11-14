package com.yakubishka.randomUser.presenter.feature

internal sealed interface UIDataState<out T> {

    data class Data<T>(val data: T): UIDataState<T>

    data object Loading : UIDataState<Nothing>

    data class Error(val error: Throwable): UIDataState<Nothing>
}