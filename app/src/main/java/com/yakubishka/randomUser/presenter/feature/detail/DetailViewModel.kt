package com.yakubishka.randomUser.presenter.feature.detail

import com.yakubishka.randomUser.domain.repository.UserRepository
import com.yakubishka.randomUser.presenter.BaseViewModel
import com.yakubishka.randomUser.presenter.feature.detail.DetailContract.Event
import com.yakubishka.randomUser.presenter.feature.detail.DetailContract.State
import com.yakubishka.randomUser.presenter.SideViewEffect
import com.yakubishka.randomUser.presenter.feature.detail.model.toDetailUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
internal class DetailViewModel @Inject constructor(
    private val repository: UserRepository,
) : BaseViewModel<Event, State, SideViewEffect>() {

    init {
        repository.selectedUser.onEach {
            updateState { copy(user = it?.toDetailUI()) }
        }.launchIn(viewModelScope)
    }

    override fun onError(exception: Throwable) = Unit

    override fun createInitState() = State.default()

    override fun onEvent(event: Event) {

    }
}