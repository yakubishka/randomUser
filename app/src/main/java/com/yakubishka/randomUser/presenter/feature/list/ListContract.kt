package com.yakubishka.randomUser.presenter.feature.list

import com.yakubishka.randomUser.presenter.ViewEvent
import com.yakubishka.randomUser.presenter.ViewState
import com.yakubishka.randomUser.presenter.feature.UIDataState
import com.yakubishka.randomUser.presenter.feature.list.model.UserItemModel

internal interface ListContract {

    data class State(
        val searchText: String,
        val users: UIDataState<List<UserItemModel>>,
    ): ViewState {
        companion object {
            fun default() = State(users = UIDataState.Loading, searchText = "")
        }
    }

    sealed interface Event: ViewEvent {

        data object RefreshList: Event
        data class Search(val query: String): Event
        data class ItemClick(val index: Int): Event
    }
}