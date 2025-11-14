package com.yakubishka.randomUser.presenter.feature.list

import com.yakubishka.randomUser.data.model.UserDto
import com.yakubishka.randomUser.domain.repository.UserRepository
import com.yakubishka.randomUser.presenter.BaseViewModel
import com.yakubishka.randomUser.presenter.SideViewEffect
import com.yakubishka.randomUser.presenter.feature.UIDataState
import com.yakubishka.randomUser.presenter.feature.list.ListContract.Event
import com.yakubishka.randomUser.presenter.feature.list.ListContract.State
import com.yakubishka.randomUser.presenter.feature.list.model.toListUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class ListViewModel @Inject constructor(
    private val repository: UserRepository,
) : BaseViewModel<Event, State, SideViewEffect>() {

    init {
        loadList(force = true, searchText = "")
    }

    override fun onError(exception: Throwable) {
        updateState {
            copy(users = UIDataState.Error(exception))
        }
    }

    override fun createInitState() = State.default()

    override fun onEvent(event: Event) {
        when(event) {
            Event.RefreshList -> loadList(force = true, searchText = currentState.searchText)
            is Event.Search -> {
                updateState { copy(searchText = event.query) }
                loadList(force = false, searchText = event.query)
            }

            is Event.ItemClick -> repository.setSelectedUser(event.index)
        }
    }

    private fun loadList(force: Boolean, searchText: String) {
        updateState { copy(users = UIDataState.Loading) }
        viewModelScope.launch {
            val users = repository.getUsers(search = searchText, force = force)
            updateState {
                copy(
                    users = UIDataState.Data(users.map(UserDto::toListUI))
                )
            }
        }
    }
}