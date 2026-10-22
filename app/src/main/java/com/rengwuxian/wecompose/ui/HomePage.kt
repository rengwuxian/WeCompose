package com.rengwuxian.wecompose.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import com.rengwuxian.wecompose.WeViewModel
import com.rengwuxian.wecompose.data.Chat
import com.rengwuxian.wecompose.ui.theme.WeComposeTheme
import kotlinx.serialization.Serializable

@Serializable
object Home : NavKey

@Composable
fun HomePage(viewModel: WeViewModel, pagerState: PagerState, showNavBar: Boolean,
             onSelected: (Int) -> Unit, onOpenChat: (Chat) -> Unit) {
  Column {
    HorizontalPager(
      pagerState,
      Modifier
        .background(WeComposeTheme.colors.background)
        .statusBarsPadding()
        .weight(1f),
      userScrollEnabled = showNavBar
    ) { page ->
      when (page) {
        0 -> ChatList(viewModel.chats, onOpenChat)
        1 -> ContactList(viewModel.contacts)
        2 -> DiscoveryList()
        3 -> MeList()
      }
    }
    if (showNavBar) {
      WeNavigationBar(pagerState.currentPage, onSelected = onSelected)
    }
  }
}
