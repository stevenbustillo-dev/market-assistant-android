package market_assistant.app.theme

import androidx.compose.ui.unit.dp
import ui.theme.Shadow
import ui.theme.ShadowSize

internal val shadows: Map<Shadow, List<ShadowSize>> = mapOf(
    Shadow.NONE to listOf(),
    Shadow.XS to listOf(
        ShadowSize(offsetX = 0.0.dp, offsetY = 1.0.dp, blur = 2.0.dp, spread = 0.0.dp),
    ),
    Shadow.SM to listOf(
        ShadowSize(offsetX = 0.0.dp, offsetY = 1.0.dp, blur = 3.0.dp, spread = 0.0.dp),
        ShadowSize(offsetX = 0.0.dp, offsetY = 1.0.dp, blur = 2.0.dp, spread = (-1.0).dp),
    ),
    Shadow.MD to listOf(
        ShadowSize(offsetX = 0.0.dp, offsetY = 4.0.dp, blur = 6.0.dp, spread = (-1.0).dp),
        ShadowSize(offsetX = 0.0.dp, offsetY = 2.0.dp, blur = 4.0.dp, spread = (-2.0).dp),
    ),
    Shadow.LG to listOf(
        ShadowSize(offsetX = 0.0.dp, offsetY = 10.0.dp, blur = 15.0.dp, spread = (-3.0).dp),
        ShadowSize(offsetX = 0.0.dp, offsetY = 4.0.dp, blur = 6.0.dp, spread = (-4.0).dp),
    ),
    Shadow.XL to listOf(
        ShadowSize(offsetX = 0.0.dp, offsetY = 20.0.dp, blur = 25.0.dp, spread = (-5.0).dp),
        ShadowSize(offsetX = 0.0.dp, offsetY = 8.0.dp, blur = 10.0.dp, spread = (-6.0).dp),
    ),
)