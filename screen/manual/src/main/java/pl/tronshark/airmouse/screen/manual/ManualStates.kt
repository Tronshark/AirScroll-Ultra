package pl.tronshark.airmouse.screen.manual

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.annotation.StringRes
import com.halilibo.richtext.markdown.node.AstDocument
import com.halilibo.richtext.markdown.node.AstNode
import com.halilibo.richtext.markdown.node.AstNodeLinks
import pl.tronshark.airmouse.core.common.types.ManualPageType
import pl.tronshark.airmouse.core.ui.R as coreR

sealed class ManualAction

sealed class ManualUserAction : ManualAction() {
    data class ChangePage(
        val page: ManualPageType,
        val isDarkMode: Boolean
    ) : ManualUserAction()
}

data class ManualViewState(
    val page: ManualPageType = ManualPageType.AboutAirMouse,
    val markdownNode: AstNode = AstNode(type = AstDocument, links = AstNodeLinks())
)

internal data class ManualPageData(
    @param:RawRes val fileId: Int,
    @param:DrawableRes val iconId: Int,
    @param:DrawableRes val filledIconId: Int? = null,
    @param:StringRes val labelId: Int,
    @param:StringRes val descId: Int? = null,
    val featuresBefore: Set<ManualPageFeature> = emptySet(),
    val featuresAfter: Set<ManualPageFeature> = emptySet()
)

sealed class ManualPageFeature {
    data object AppInfo : ManualPageFeature()
    data object Banners : ManualPageFeature()
}

internal val manualPageData = mapOf(
    ManualPageType.AboutAirMouse to ManualPageData(
        fileId = R.raw.manual_page_about_pen_mouse_s,
        iconId = R.drawable.ic_spen,
        filledIconId = R.drawable.ic_spen_filled,
        labelId = R.string.manual_page_about_penmouse_s,
        featuresBefore = setOf(ManualPageFeature.AppInfo),
        featuresAfter = setOf(ManualPageFeature.Banners)
    ),
    ManualPageType.HowToUse to ManualPageData(
        fileId = R.raw.manual_page_how_to_use,
        iconId = R.drawable.ic_question_mark,
        labelId = R.string.manual_page_how_to_use
    ),
    ManualPageType.Troubleshooting to ManualPageData(
        fileId = R.raw.manual_page_troubleshooting,
        iconId = R.drawable.ic_error,
        filledIconId = R.drawable.ic_error_filled,
        labelId = R.string.manual_page_troubleshooting
    ),
    ManualPageType.PreparationStep1 to ManualPageData(
        fileId = R.raw.manual_page_preparation_step_1,
        iconId = R.drawable.ic_preparation_1,
        filledIconId = R.drawable.ic_preparation_1_filled,
        labelId = R.string.manual_page_step_1,
        descId = R.string.manual_page_step_1_desc,
    ),
    ManualPageType.PreparationStep2 to ManualPageData(
        fileId = R.raw.manual_page_preparation_step_2,
        iconId = R.drawable.ic_preparation_2,
        filledIconId = R.drawable.ic_preparation_2_filled,
        labelId = R.string.manual_page_step_2,
        descId = R.string.manual_page_step_2_desc,
    ),
    ManualPageType.PreparationStep3 to ManualPageData(
        fileId = R.raw.manual_page_preparation_step_3,
        iconId = R.drawable.ic_preparation_3,
        labelId = R.string.manual_page_step_3,
        descId = R.string.manual_page_step_3_desc,
    ),
    ManualPageType.MouseMode to ManualPageData(
        fileId = R.raw.manual_page_mouse,
        iconId = coreR.drawable.ic_mouse_mode,
        filledIconId = coreR.drawable.ic_mouse_mode_filled,
        labelId = coreR.string.pen_mode_mouse,
    ),
    ManualPageType.ScrollMode to ManualPageData(
        fileId = R.raw.manual_page_scroll,
        iconId = coreR.drawable.ic_scroll_mode,
        filledIconId = coreR.drawable.ic_scroll_mode_filled,
        labelId = coreR.string.pen_mode_scroll,
    )
)