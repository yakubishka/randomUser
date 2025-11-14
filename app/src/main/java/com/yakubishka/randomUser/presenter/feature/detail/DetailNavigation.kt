package com.yakubishka.randomUser.presenter.feature.detail

import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.yakubishka.randomUser.presenter.Routes

internal fun NavGraphBuilder.detailScreen(navController: NavHostController) {
    composable(Routes.detail){
        val viewModel = hiltViewModel<DetailViewModel>()
        val state: DetailContract.State by viewModel.state.collectAsStateWithLifecycle(
            context = viewModel.viewModelScope.coroutineContext,
        )
        DetailScreen(navController, state, viewModel::sendEvent)
    }
}