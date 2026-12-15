package ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.shadow.Shadow as ComposeShadow

enum class Scheme {
    LIGHT, DARK,
}

enum class SchemePreference {
    SYSTEM, LIGHT, DARK,
}

enum class Priority {
    NEUTRAL, PRIMARY, SECONDARY, DANGER,
}

data class Colors(
    val background: Color,

    val surface: Color,

    val subtle: Color, val subtlePressed: Color, val subtleDisabled: Color,

    val accent: Color, val accentDisabled: Color,

    val foreground: Color, val foregroundDisabled: Color,

    val shadow: Color,
)

private val defaultColors = Colors(
    background = Color.LightGray,

    surface = Color.White,

    subtle = Color.Gray, subtlePressed = Color.Gray, subtleDisabled = Color.Gray,

    accent = Color.DarkGray, accentDisabled = Color.DarkGray,

    foreground = Color.Black, foregroundDisabled = Color.Black,

    shadow = Color.Black,
)

enum class Typography {
    TITLE, SUB_TITLE, BODY, BODY_NUMBER, CAPTION, LABEL, INPUT, HINT,
}

class TypographyFont(
    val family: FontFamily,
    val size: TextUnit,
    val line: TextUnit,
    val weight: FontWeight,
    val style: FontStyle,
    val spacing: TextUnit,
)

private val defaultTypographyFont = TypographyFont(
    family = FontFamily.SansSerif,
    size = 16.sp,
    line = 24.sp,
    weight = FontWeight.Normal,
    style = FontStyle.Normal,
    spacing = 0.5.sp,
)

enum class Border {
    NONE, HAIRLINE, EDGE, THICK, HEAVY,
}

enum class Radius { NONE, XS, SM, MD, LG, XL, FULL, }

enum class Spacing { NONE, XS, SM, MD, LG, XL, }

enum class Size { XS, SM, MD, LG, XL, XL2, XL3, XL4, XL5, XL6, }

enum class Shadow { NONE, XS, SM, MD, LG, XL, }

data class ShadowSize(val offsetX: Dp, val offsetY: Dp, val blur: Dp, val spread: Dp)

private val LocalTheme = staticCompositionLocalOf { Theme.Values() }

object Theme {
    val scheme: Scheme
        @Composable @ReadOnlyComposable get() = LocalTheme.current.scheme

    val colors: Map<Scheme, Map<Priority, Colors>>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.colors

    val typographies: Map<Typography, TypographyFont>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.typographies

    val borders: Map<Border, Dp>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.borders

    val radii: Map<Radius, Dp>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.radii

    val spaces: Map<Spacing, Dp>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.spaces

    val sizes: Map<Size, Dp>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.sizes

    val shadows: Map<Shadow, List<ShadowSize>>
        @Composable @ReadOnlyComposable get() = LocalTheme.current.shadows

    class Values(
        val scheme: Scheme = Scheme.LIGHT,
        val colors: Map<Scheme, Map<Priority, Colors>> = mapOf(),
        val typographies: Map<Typography, TypographyFont> = mapOf(),
        val borders: Map<Border, Dp> = mapOf(),
        val radii: Map<Radius, Dp> = mapOf(),
        val spaces: Map<Spacing, Dp> = mapOf(),
        val sizes: Map<Size, Dp> = mapOf(),
        val shadows: Map<Shadow, List<ShadowSize>> = mapOf(),
    )

    @Composable
    @ReadOnlyComposable
    private fun getColors(scheme: Scheme, priority: Priority): Colors =
        colors[scheme]?.get(priority) ?: colors[scheme]?.get(Priority.NEUTRAL)
        ?: colors[scheme]?.values?.firstOrNull() ?: colors.values.firstNotNullOfOrNull {
            it[priority] ?: it[Priority.NEUTRAL] ?: it.values.firstOrNull()
        } ?: defaultColors

    @Composable
    @ReadOnlyComposable
    fun getSchemeColors(priority: Priority): Colors = getColors(scheme, priority)

    @Composable
    @ReadOnlyComposable
    fun getInverseSchemeColors(priority: Priority): Colors = getColors(
        if (scheme == Scheme.LIGHT) Scheme.DARK else Scheme.LIGHT, priority
    )

    @Composable
    @ReadOnlyComposable
    fun getTypography(typography: Typography): TypographyFont =
        typographies[typography] ?: defaultTypographyFont

    @Composable
    @ReadOnlyComposable
    fun getBorder(border: Border): Dp = borders[border] ?: 0.dp

    @Composable
    @ReadOnlyComposable
    fun getRadius(radius: Radius): Dp = radii[radius] ?: 0.dp

    @Composable
    @ReadOnlyComposable
    fun getSpacing(spacing: Spacing): Dp = spaces[spacing] ?: 0.dp

    @Composable
    @ReadOnlyComposable
    fun getSize(size: Size): Dp = sizes[size] ?: 0.dp

    @Composable
    @ReadOnlyComposable
    fun getShadow(shadow: Shadow): List<ShadowSize> = shadows[shadow] ?: listOf()
}

@Composable
fun Theme(
    schemePreference: SchemePreference,
    colors: Map<Scheme, Map<Priority, Colors>> = Theme.colors,
    typographies: Map<Typography, TypographyFont> = Theme.typographies,
    borders: Map<Border, Dp> = Theme.borders,
    radii: Map<Radius, Dp> = Theme.radii,
    spaces: Map<Spacing, Dp> = Theme.spaces,
    sizes: Map<Size, Dp> = Theme.sizes,
    shadows: Map<Shadow, List<ShadowSize>> = Theme.shadows,
    lightColorScheme: ColorScheme = MaterialTheme.colorScheme,
    darkColorScheme: ColorScheme = MaterialTheme.colorScheme,
    dynamicColor: Boolean = false,
    shapes: Shapes = MaterialTheme.shapes,
    typography: androidx.compose.material3.Typography = MaterialTheme.typography,
    content: @Composable () -> Unit,
) {
    val scheme: Scheme = when (schemePreference) {
        SchemePreference.SYSTEM -> if (isSystemInDarkTheme()) Scheme.DARK else Scheme.LIGHT
        SchemePreference.LIGHT -> Scheme.LIGHT
        SchemePreference.DARK -> Scheme.DARK
    }
    val theme = Theme.Values(
        scheme = scheme,
        colors = colors,
        typographies = typographies,
        borders = borders,
        radii = radii,
        spaces = spaces,
        sizes = sizes,
        shadows = shadows,
    )
    val darkTheme = scheme == Scheme.DARK
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> darkColorScheme
        else -> lightColorScheme
    }
    CompositionLocalProvider(
        value = LocalTheme provides theme
    ) {
        MaterialTheme(
            colorScheme = colorScheme, shapes = shapes, typography = typography, content = content
        )
    }
}

@Composable
fun Modifier.dropShadows(
    shape: Shape,
    shadow: Shadow,
    color: Color,
    blendMode: BlendMode = BlendMode.SrcOver,
    disabled: Boolean = false
): Modifier {
    if (disabled) {
        return this
    }
    val layers = Theme.getShadow(shadow)
    if (layers.isEmpty()) {
        return this
    }
    return layers.fold(this) { acc, size ->
        acc.dropShadow(
            shape = shape,
            shadow = ComposeShadow(
                radius = size.blur,
                color = color,
                spread = size.spread,
                offset = DpOffset(x = size.offsetX, y = size.offsetY),
                blendMode = blendMode
            ),
        )
    }
}