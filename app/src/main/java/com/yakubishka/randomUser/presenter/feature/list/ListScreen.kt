package com.yakubishka.randomUser.presenter.feature.list

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.yakubishka.randomUser.R
import com.yakubishka.randomUser.presenter.Routes
import com.yakubishka.randomUser.presenter.feature.UIDataState
import com.yakubishka.randomUser.presenter.feature.list.ListContract.Event
import com.yakubishka.randomUser.presenter.feature.list.ListContract.State
import com.yakubishka.randomUser.presenter.feature.list.model.UserItemModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
internal fun ListScreen(navController: NavHostController, state: State, sendEvent: (Event) -> Unit) {
    Scaffold(
        topBar = {
            Box(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 50.dp)) {
                Text(
                    text = stringResource(R.string.list_screen_title),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
    ) { paddingValues ->
        Column(Modifier.padding(top = paddingValues.calculateTopPadding())) {
            var query by remember { mutableStateOf(state.searchText) }
            query.useDebounce(500L) { searchQuery ->
                if (searchQuery != state.searchText) {
                    sendEvent(Event.Search(searchQuery))
                }
            }
            SearchBar(
                query = query,
                onQueryChange = { query = it },
                onSearch = { },
                active = false,
                onActiveChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(10.dp),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.list_search_placeholder_text),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray,
                    )
                },
                content = {},
            )

            val pullRefreshState = rememberPullRefreshState(
                refreshing = state.users == UIDataState.Loading,
                onRefresh = { sendEvent(Event.RefreshList) }
            )

            Box(
                Modifier
                    .pullRefresh(state = pullRefreshState)
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                LazyColumn(modifier = Modifier.fillMaxHeight()) {
                    when (val dataState = state.users) {
                        is UIDataState.Data -> {
                            val users = dataState.data
                            items(users.size) { index ->
                                Item(item = users[index]) {
                                    sendEvent(Event.ItemClick(index))
                                    navController.navigate(Routes.detail)
                                }
                            }
                        }

                        is UIDataState.Error -> {
                            item {
                                Text(
                                    text = stringResource(R.string.list_load_error),
                                    style = MaterialTheme.typography.bodyLarge,
                                )
                            }
                        }

                        else -> {}
                    }
                }
                PullRefreshIndicator(
                    refreshing = state.users == UIDataState.Loading,
                    state = pullRefreshState,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }

        }
    }
}

@Composable
private fun Item(
    item: UserItemModel,
    onTileClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .height(100.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        onClick = onTileClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(16.dp)
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(item.image)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .align(alignment = Alignment.CenterVertically),
                placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                onError = {
                    Log.e("ERROR", it.toString())
                }
            )
            Column(
                modifier =
                    Modifier
                        .align(alignment = Alignment.CenterVertically)
                        .padding(start = 16.dp)
            ) {
                Text(
                    text = item.fullName,
                    fontWeight = FontWeight.Bold
                )
                Text(text = item.address)
            }
        }
    }
}

@Composable
private fun <T> T.useDebounce(delayMillis: Long, onChange: (T) -> Unit): T {
    val state by rememberUpdatedState(this)
    val coroutineScope = rememberCoroutineScope()
    DisposableEffect(state) {
        val job = coroutineScope.launch {
            delay(delayMillis)
            onChange(state)
        }
        onDispose { job.cancel() }
    }
    return state
}