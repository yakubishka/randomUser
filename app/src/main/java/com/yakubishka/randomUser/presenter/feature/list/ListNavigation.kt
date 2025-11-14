package com.yakubishka.randomUser.presenter.feature.list

import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.yakubishka.randomUser.presenter.Routes

internal fun NavGraphBuilder.listScreen(navController: NavHostController) {
    composable(Routes.list){
        val viewModel = hiltViewModel<ListViewModel>()
        val state: ListContract.State by viewModel.state.collectAsStateWithLifecycle(
            context = viewModel.viewModelScope.coroutineContext,
        )
        ListScreen(navController, state, viewModel::sendEvent)
    }
}