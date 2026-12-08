package pl.tronshark.airmouse.screen.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import kotlinx.coroutines.launch
import pl.tronshark.airmouse.core.ui.theme.AirMouseTheme
import pl.tronshark.airmouse.core.ui.theme.hazeUltraThinSurface
import pl.tronshark.airmouse.screen.settings.R
import pl.tronshark.airmouse.screen.settings.SettingTabs
import pl.tronshark.airmouse.core.ui.R as coreR

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingsTopAppBar(
    localHazeState: HazeState,
    pagerState: PagerState,
    modifier: Modifier = Modifier,
    resetSettingsDialogClicked: (Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .hazeEffect(state = localHazeState, style = hazeUltraThinSurface())
            .background(Color(0xCC120D1F))
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "AIRSCROLL",
                    color = Color(0xFFD6B6FF),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.8.sp
                )
                Text(
                    text = stringResource(coreR.string.screen_settings),
                    color = Color(0xFFF7F1FF),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black
                )
            }
            IconButton(onClick = { resetSettingsDialogClicked(true) }) {
                Icon(
                    painter = painterResource(R.drawable.ic_reset_settings),
                    contentDescription = stringResource(R.string.settings_reset_to_defaults),
                    tint = Color(0xFFEADFFF)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 4.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                .padding(5.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SettingTabs.entries.forEachIndexed { index, tab ->
                val selected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .then(
                            if (selected) Modifier.background(
                                Brush.horizontalGradient(listOf(Color(0x59FF62D8), Color(0x597B5CFF)))
                            ).border(1.dp, Color(0x66FF8CE1), RoundedCornerShape(12.dp))
                            else Modifier
                        )
                        .clickable { scope.launch { pagerState.animateScrollToPage(index) } }
                        .padding(vertical = 11.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(tab.tabNameId),
                        color = if (selected) Color.White else Color(0xFFD8CFEE),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewSettingsAppTopBar() {
    AirMouseTheme {
        Surface {
            SettingsTopAppBar(
                localHazeState = HazeState(),
                pagerState = rememberPagerState { SettingTabs.entries.size },
                resetSettingsDialogClicked = {}
            )
        }
    }
}
