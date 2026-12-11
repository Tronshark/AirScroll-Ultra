package pl.tronshark.airmouse.screen.settings.tab.general

import dagger.hilt.android.lifecycle.HiltViewModel
import pl.tronshark.airmouse.core.common.utils.PreferencesManager
import pl.tronshark.airmouse.screen.settings.mvi.SettingsTabViewModel
import pl.tronshark.airmouse.screen.settings.mvi.SettingsViewAction
import javax.inject.Inject

@HiltViewModel
internal class SettingsGeneralViewModel @Inject constructor(
    preferencesManager: PreferencesManager
) : SettingsTabViewModel<SettingsGeneralState>(
    preferencesManager = preferencesManager,
    startState = SettingsGeneralState()
) {
    override fun onViewAction(action: SettingsViewAction) = when (action) {
        is SettingsViewAction.RefreshData -> refreshSettingsData()
        else -> Unit
    }

    override fun refreshSettingsData() = updateState { SettingsGeneralState() }
}
