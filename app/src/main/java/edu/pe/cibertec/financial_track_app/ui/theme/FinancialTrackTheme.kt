package edu.pe.cibertec.financial_track_app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val Teal40   = Color(0xFF03DAC5)   // Secundario modo claro
private val Teal80   = Color(0xFF66FFF9)   // Secundario modo oscuro

private val White    = Color(0xFFFFFFFF)
private val Black    = Color(0xFF000000)
private val DarkGray = Color(0xFF1E1E1E)
private val ErrorRed = Color(0xFFD32F2F)

// ☀️ Modo claro
private val LightColors = lightColorScheme(
    primary = Purple40,
    onPrimary = White,
    secondary = Teal40,
    onSecondary = White,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    error = ErrorRed,
    onError = White
)

// 🌙 Modo oscuro
private val DarkColors = darkColorScheme(
    primary = Purple80,
    onPrimary = Black,
    secondary = Teal80,
    onSecondary = Black,
    background = DarkGray,
    onBackground = White,
    surface = DarkGray,
    onSurface = White,
    error = ErrorRed,
    onError = Black
)

@Composable
fun FinancialTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // puedes definir tu Typography en otro archivo
        content = content
    )
}
