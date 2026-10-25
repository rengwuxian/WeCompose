package com.rengwuxian.wecompose

import android.os.Build
import android.os.Bundle
import android.view.WindowInsetsController.APPEARANCE_LIGHT_CAPTION_BARS
import android.view.WindowInsetsController.APPEARANCE_TRANSPARENT_CAPTION_BAR_BACKGROUND
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.BackNavigationBehavior
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND
import com.rengwuxian.wecompose.ui.ChatDetails
import com.rengwuxian.wecompose.ui.ChatDetailsPage
import com.rengwuxian.wecompose.ui.ChatDetailsPlaceholder
import com.rengwuxian.wecompose.ui.Home
import com.rengwuxian.wecompose.ui.HomePage
import com.rengwuxian.wecompose.ui.WeNavigationRail
import com.rengwuxian.wecompose.ui.theme.WeComposeTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  val viewModel: WeViewModel by viewModels()

  @OptIn(ExperimentalMaterial3AdaptiveApi::class)
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val insetsController = WindowCompat.getInsetsController(window, window.decorView)

    lifecycleScope.launch {
      viewModel.isLightThemeFlow.collect {
        insetsController.isAppearanceLightStatusBars = it
        if (Build.VERSION.SDK_INT > 35) {
          val mask = APPEARANCE_TRANSPARENT_CAPTION_BAR_BACKGROUND or APPEARANCE_LIGHT_CAPTION_BARS
          val value = APPEARANCE_TRANSPARENT_CAPTION_BAR_BACKGROUND or if (it) APPEARANCE_LIGHT_CAPTION_BARS else 0
          window.insetsController?.setSystemBarsAppearance(value, mask)
        }
      }
    }

    setContent {
      WeComposeTheme(viewModel.theme) {
        val pagerState = rememberPagerState { 4 }
        val scope = rememberCoroutineScope()
        val useRail = currentWindowAdaptiveInfoV2().windowSizeClass
          .isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND)
        val backStack = rememberNavBackStack(Home)
        Row(Modifier.fillMaxSize()) {
          if (useRail) {
            WeNavigationRail(pagerState.currentPage,
              {
                while (backStack.size > 1) {
                  backStack.removeLastOrNull()
                }
                scope.launch { pagerState.scrollToPage(it) }
              })
          }
          NavDisplay(
            backStack,
            Modifier.clipToBounds(),
            sceneStrategies = listOf(rememberListDetailSceneStrategy(
              backNavigationBehavior = BackNavigationBehavior.PopUntilContentChange,
              directive = calculatePaneScaffoldDirective(currentWindowAdaptiveInfoV2())
                .copy(horizontalPartitionSpacerSize = 0.dp)
            )),
            entryDecorators = listOf(
              rememberSaveableStateHolderNavEntryDecorator(),
              rememberViewModelStoreNavEntryDecorator()
            ),
            transitionSpec = {
              slideInHorizontally(initialOffsetX = { it }) togetherWith
                  slideOutHorizontally(targetOffsetX = { -it / 2 })
            },
            popTransitionSpec = {
              slideInHorizontally(initialOffsetX = { -it / 2 }) togetherWith
                  slideOutHorizontally(targetOffsetX = { it })
            },
            predictivePopTransitionSpec = {
              slideInHorizontally(initialOffsetX = { -it / 2 }) togetherWith
                  slideOutHorizontally(targetOffsetX = { it })
            },
            entryProvider = entryProvider {
              entry<Home>(
                metadata = ListDetailSceneStrategy.listPane(
                  detailPlaceholder = {
                    ChatDetailsPlaceholder()
                  }
                )
              ) { HomePage(viewModel, pagerState, !useRail,
                {scope.launch { pagerState.animateScrollToPage(it) } }
                ) {
                while (backStack.size > 1) {
                  backStack.removeLastOrNull()
                }
                backStack.add(ChatDetails(it.friend.id)) }
              }
              entry<ChatDetails>(
                metadata = ListDetailSceneStrategy.detailPane()
              ) { ChatDetailsPage(viewModel, it.userId) }
            })
        }
      }
    }
  }
}
