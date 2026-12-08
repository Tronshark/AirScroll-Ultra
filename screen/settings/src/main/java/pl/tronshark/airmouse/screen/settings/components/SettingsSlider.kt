package pl.tronshark.airmouse.screen.settings.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import pl.tronshark.airmouse.core.common.utils.PrefKey
import pl.tronshark.airmouse.core.ui.theme.pad_s
import pl.tronshark.airmouse.core.ui.theme.pad_xl
import kotlin.math.round

internal fun LazyListScope.settingsSlider(
    @StringRes text: Int,
    @StringRes textOnLastValue: Int? = null,
    value: Float,
    prefKey: PrefKey<Float>,
    valueDisplay: (Float) -> String = { round(value).toInt().toString() },
    onPrefChanging: (PrefKey<Float>, Float) -> Unit = { _, _ -> },
    onPrefChanged: (PrefKey<Float>, Float) -> Unit = { _, _ -> },
) = item {
    Column(
        verticalArrangement = Arrangement.spacedBy(pad_s),
        modifier = Modifier.padding(pad_xl)
    ) {
        Text(
            text = stringResource(
                textOnLastValue.takeIf { it != null && value == prefKey.range.endInclusive }
                    ?: text,
                valueDisplay(value)
            ),
            color = Color(0xFFF7F1FF),
            style = MaterialTheme.typography.bodyLarge
        )
        var sliderValue by remember(value) { mutableFloatStateOf(value) }
        Slider(
            value = sliderValue,
            onValueChange = {
                val roundedValue = (round(it / prefKey.step)) * prefKey.step
                sliderValue = roundedValue
                onPrefChanging(prefKey, roundedValue)
            },
            valueRange = prefKey.range,
            onValueChangeFinished = { onPrefChanged(prefKey, sliderValue) },
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFFF7AE2),
                activeTrackColor = Color(0xFFFF62D8),
                inactiveTrackColor = Color.White.copy(alpha = 0.15f)
            )
        )
    }
}
