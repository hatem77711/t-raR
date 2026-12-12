package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = Color.White,
    primaryContainer = BlushTerracotta,
    onPrimaryContainer = DeepTerracottaText,
    secondary = SageSecondary,
    onSecondary = Color.White,
    secondaryContainer = MistSage,
    onSecondaryContainer = DeepSageText,
    tertiary = HoneyTertiary,
    onTertiary = Color.White,
    tertiaryContainer = ButterCream,
    onTertiaryContainer = DeepHoneyText,
    background = OatmealCream,
    onBackground = EspressoInk,
    surface = OatmealCream,
    onSurface = EspressoInk,
    surfaceVariant = WarmLinen,
    onSurfaceVariant = WarmUmber,
    surfaceContainerLow = WarmLinen,
    surfaceContainer = SoftAlmond,
    outline = StoneBorder,
    outlineVariant = Color(0xFFE7DDD0)
)

private val DarkColorScheme = darkColorScheme(
    primary = CoralGlow,
    onPrimary = Color(0xFF47160F),
    primaryContainer = CoralContainerDark,
    onPrimaryContainer = Color(0xFFFFDAD4),
    secondary = SageGlow,
    onSecondary = Color(0xFF162B15),
    secondaryContainer = SageContainerDark,
    onSecondaryContainer = Color(0xFFD5EBD0),
    tertiary = HoneyGlow,
    onTertiary = Color(0xFF3E2600),
    tertiaryContainer = HoneyContainerDark,
    onTertiaryContainer = Color(0xFFFFDFAA),
    background = BurrowCharcoal,
    onBackground = CreamInk,
    surface = BurrowCharcoal,
    onSurface = CreamInk,
    surfaceVariant = DeepCocoa,
    onSurfaceVariant = SoftTaupe,
    surfaceContainerLow = DeepCocoa,
    surfaceContainer = SmokedOak,
    outline = DarkBorder,
    outlineVariant = Color(0xFF3A3029)
)

val RatShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun RatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = RatShapes,
        content = content
    )
}
