package market_assistant.app.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import market_assistant.R
import ui.theme.Typography
import ui.theme.TypographyFont

private val rakkasFamily = FontFamily(
    Font(R.font.rakkas_regular, FontWeight.W400)
)

private val montserratFamily = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.W400),
    Font(R.font.montserrat_medium, FontWeight.W500),
    Font(R.font.montserrat_semi_bold, FontWeight.W600)
)

private val sourceCodeProFamily = FontFamily(
    Font(R.font.source_code_pro_regular, FontWeight.W400)
)

internal val typographies: Map<Typography, TypographyFont> = mapOf(
    Typography.TITLE to TypographyFont(
        family = rakkasFamily,
        size = 40.sp,
        line = 48.sp,
        weight = FontWeight.W500,
        style = FontStyle.Normal,
        spacing = 1.0.sp
    ), Typography.SUB_TITLE to TypographyFont(
        family = rakkasFamily,
        size = 32.sp,
        line = 40.sp,
        weight = FontWeight.W400,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    ), Typography.BODY to TypographyFont(
        family = montserratFamily,
        size = 16.sp,
        line = 24.sp,
        weight = FontWeight.W400,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    ), Typography.BODY_NUMBER to TypographyFont(
        family = sourceCodeProFamily,
        size = 16.sp,
        line = 24.sp,
        weight = FontWeight.W400,
        style = FontStyle.Normal,
        spacing = 0.0.sp
    ), Typography.CAPTION to TypographyFont(
        family = montserratFamily,
        size = 16.sp,
        line = 24.sp,
        weight = FontWeight.W600,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    ), Typography.LABEL to TypographyFont(
        family = montserratFamily,
        size = 16.sp,
        line = 24.sp,
        weight = FontWeight.W500,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    ), Typography.INPUT to TypographyFont(
        family = montserratFamily,
        size = 16.sp,
        line = 24.sp,
        weight = FontWeight.W400,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    ), Typography.HINT to TypographyFont(
        family = montserratFamily,
        size = 14.sp,
        line = 20.sp,
        weight = FontWeight.W400,
        style = FontStyle.Normal,
        spacing = 0.5.sp
    )
)