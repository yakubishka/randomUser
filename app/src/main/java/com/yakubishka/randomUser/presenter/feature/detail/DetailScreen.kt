package com.yakubishka.randomUser.presenter.feature.detail

import android.content.ClipData
import android.util.Log
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.toClipEntry
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.yakubishka.randomUser.R
import com.yakubishka.randomUser.presenter.feature.detail.DetailContract.Event
import com.yakubishka.randomUser.presenter.feature.detail.DetailContract.State
import com.yakubishka.randomUser.presenter.theme.Purple40
import com.yakubishka.randomUser.presenter.theme.PurpleGrey40
import com.yakubishka.randomUser.presenter.theme.PurpleGrey80
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DetailScreen(
    navHostController: NavHostController,
    state: State,
    sendEvent: (Event) -> Unit
) {
    val localClipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()
    val localContext = LocalContext.current
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.detail_screen_title),
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navHostController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                        )
                    }
                }
            )
        },
    ) { paddingValues ->
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .padding(paddingValues = paddingValues)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(state.user?.image)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape),
                placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                onError = {
                    Log.e("ERROR", it.toString())
                }
            )

            Text(
                text = state.user?.name.orEmpty(),
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                modifier = Modifier.padding(top = 20.dp),
                textAlign = TextAlign.Center,
            )

            Text(
                text = state.user?.email.orEmpty(),
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
            )

            SubtitleSection(R.string.detail_screen_contact_info)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Column(Modifier.fillMaxWidth()) {
                    Tile(
                        titleId = R.string.detail_screen_email,
                        icon = Icons.Default.MailOutline,
                        value = state.user?.email.orEmpty()
                    ) {
                        val clipData = ClipData.newPlainText(
                            localContext.getString(R.string.detail_screen_copied_message),
                            state.user?.email.orEmpty()
                        )
                        scope.launch {
                            localClipboard.setClipEntry(clipData.toClipEntry())
                        }
                    }
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    Tile(
                        titleId = R.string.detail_screen_phone,
                        icon = Icons.Default.Phone,
                        value = state.user?.phone.orEmpty(),
                    ) {
                        val clipData = ClipData.newPlainText(
                            localContext.getString(R.string.detail_screen_copied_message),
                            state.user?.phone.orEmpty()
                        )
                        scope.launch {
                            localClipboard.setClipEntry(clipData.toClipEntry())
                        }
                    }
                }
            }

            SubtitleSection(R.string.detail_screen_location)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Column(Modifier.fillMaxWidth()) {
                    Tile(
                        titleId = R.string.detail_screen_city,
                        icon = ImageVector.vectorResource(R.drawable.outline_location_city_24),
                        value = state.user?.city.orEmpty()
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    Tile(
                        titleId = R.string.detail_screen_country,
                        icon = ImageVector.vectorResource(R.drawable.outline_globe_24),
                        value = state.user?.country.orEmpty()
                    )
                }
            }
        }
    }
}

@Composable
private fun SubtitleSection(@StringRes titleId: Int) {
    Text(
        text = stringResource(titleId),
        fontWeight = FontWeight.Bold,
        color = Color.Gray,
        textAlign = TextAlign.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 16.dp, start = 16.dp, bottom = 16.dp, top = 24.dp)
    )
}

@Composable
private fun Tile(
    @StringRes titleId: Int,
    @DrawableRes icon: ImageVector,
    value: String,
    onClipClick: (() -> Unit)? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize()
                .clip(RoundedCornerShape(8.dp))
                .background(PurpleGrey80)
                .padding(8.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Purple40,
            )
        }

        Column(modifier = Modifier
            .padding(horizontal = 16.dp)
            .weight(5f)) {
            Text(
                text = stringResource(titleId),
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(
            Modifier
                .weight(1f)
                .fillMaxHeight()
        )

        if (onClipClick != null) {
            IconButton(onClick = onClipClick) {
                Icon(
                    ImageVector.vectorResource(R.drawable.outline_content_copy_24),
                    contentDescription = null,
                    tint = PurpleGrey40,
                )
            }
        }
    }
}