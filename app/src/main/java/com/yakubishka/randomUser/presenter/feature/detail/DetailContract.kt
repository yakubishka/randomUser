package com.yakubishka.randomUser.presenter.feature.detail

import com.yakubishka.randomUser.presenter.ViewEvent
import com.yakubishka.randomUser.presenter.ViewState
import com.yakubishka.randomUser.presenter.feature.detail.model.DetailModel

internal interface DetailContract {

    data class State(
        val user: DetailModel?,
    ): ViewState {
        companion object {
            fun default() = State(null)
        }
    }

    sealed interface Event: ViewEvent {

        data object Back : Event
    }
}