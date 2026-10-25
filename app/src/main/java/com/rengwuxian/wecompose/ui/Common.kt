package com.rengwuxian.wecompose.ui

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.systemGestureExclusion
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rengwuxian.wecompose.R
import com.rengwuxian.wecompose.WeViewModel
import com.rengwuxian.wecompose.ui.theme.WeComposeTheme

@Composable
fun WeTopBar(title: String, onBack: (() -> Unit)? = null) {
  val viewModel: WeViewModel = viewModel(LocalActivity.current as ViewModelStoreOwner)
  var startPadding by remember { mutableStateOf(0.dp) }
  var endPadding by remember { mutableStateOf(0.dp) }
  val density = LocalDensity.current
  val view = LocalView.current
  Box(Modifier.background(WeComposeTheme.colors.background).fillMaxWidth()
    .onPlaced {
      val insets = ViewCompat.getRootWindowInsets(view)
      val rects = insets?.getBoundingRects(WindowInsetsCompat.Type.captionBar()) ?: emptyList()
      val bounds = it.boundsInWindow()
      var start = 0f
      var end = 0f
      for (rect in rects) {
        if (rect.left <= bounds.left && rect.right > bounds.left) {
          start = rect.right - bounds.left
        }
        if (rect.left < bounds.right && rect.right >= bounds.right) {
          end = bounds.right - rect.left
        }
      }
      with(density) {
        startPadding = start.toDp()
        endPadding = end.toDp()
      }
    }.padding(start = startPadding, end = endPadding)) {
    Row(Modifier.height(40.dp)
    ) {
      if (onBack != null) {
        Icon(
          painterResource(R.drawable.ic_back),
          null,
          Modifier
            .systemGestureExclusion()
            .clickable(onClick = onBack)
            .align(Alignment.CenterVertically)
            .size(36.dp)
            .padding(8.dp),
          tint = WeComposeTheme.colors.icon
        )
      }
      Spacer(Modifier.weight(1f))
      Icon(
        painterResource(R.drawable.ic_palette),
        "切换主题",
        Modifier
          .systemGestureExclusion()
          .clickable { viewModel.switchTheme() }
          .align(Alignment.CenterVertically)
          .size(36.dp)
          .padding(8.dp),
        tint = WeComposeTheme.colors.icon
      )
    }
    Text(title, Modifier.align(Alignment.Center), color = WeComposeTheme.colors.textPrimary)
  }
}