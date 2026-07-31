package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.graphics.Color

private val DarkColorScheme = lightColorScheme(
    primary = LogoGold,
    onPrimary = PureWhite,
    secondary = LogoRoseGold,
    onSecondary = PureWhite,
    tertiary = LogoRosePink,
    onTertiary = PureWhite,
    background = LogoBackground,
    onBackground = LogoDarkBrown,
    surface = White,
    onSurface = LogoDarkBrown,
    surfaceVariant = WarmCream,
    onSurfaceVariant = LogoDarkBrown,
    outline = BorderLight
)

private val LightColorScheme = lightColorScheme(
    primary = LogoGold,
    onPrimary = PureWhite,
    secondary = LogoRoseGold,
    onSecondary = PureWhite,
    tertiary = LogoRosePink,
    onTertiary = PureWhite,
    background = LogoBackground,
    onBackground = LogoDarkBrown,
    surface = White,
    onSurface = LogoDarkBrown,
    surfaceVariant = WarmCream,
    onSurfaceVariant = LogoDarkBrown,
    outline = BorderLight
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Set to false by default so our custom brand colors are used immediately
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
