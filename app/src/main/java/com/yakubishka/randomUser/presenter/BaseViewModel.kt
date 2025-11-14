package com.yakubishka.randomUser.presenter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

interface ViewState

interface ViewEvent

interface SideViewEffect

abstract class BaseViewModel<in Event: ViewEvent, UIState: ViewState, Effect: SideViewEffect> : ViewModel() {

    private val handler = CoroutineExceptionHandler { _, exception ->
        onError(exception = exception)
    }

    private var job = SupervisorJob()
    protected val viewModelScope = CoroutineScope(Main + job + handler)

    init {
        viewModelScope.launch {
            _event.collect(::onEvent)
        }
    }

    private val initState: UIState by lazy { createInitState() }
    val state = MutableStateFlow(initState)
    protected val currentState: UIState by state::value

    private val _event: MutableSharedFlow<Event> = MutableSharedFlow()
    private val _effect: Channel<Effect> = Channel(Channel.BUFFERED)

    protected abstract fun onError(exception: Throwable)
    protected abstract fun createInitState(): UIState

    fun sendEvent(event: Event) {
        viewModelScope.launch { this@BaseViewModel._event.emit(event) }
    }

    protected fun updateState(reducer: UIState.() -> UIState) {
        state.update(reducer)
    }

    protected fun sendEffect(reducer: () -> Effect) {
        viewModelScope.launch { _effect.send(reducer()) }
    }

    protected abstract fun onEvent(event: Event)

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }
}