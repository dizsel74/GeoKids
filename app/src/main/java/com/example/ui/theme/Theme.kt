package com.example.ui.theme

import android.provider.Settings
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// GeoKids v3 - Material 3 Expressive con la paleta Cohete
// Mismos valores que la colección "GeoKids M3" del Figma (página "Material 3 (v3)").
// Requiere material3 1.4.0 o superior (roles surfaceContainer* y MotionScheme Expressive).

private val LightColors = lightColorScheme(
    primary = Color(0xFF0062CC),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6E3FF),
    onPrimaryContainer = Color(0xFF001B3D),
    inversePrimary = Color(0xFFA9C7FF),

    secondary = Color(0xFF6E5D00),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFD60A),     // Indicador de NavigationBar, segmento activo
    onSecondaryContainer = Color(0xFF162B4E),

    tertiary = Color(0xFFE0004A),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD9DE),
    onTertiaryContainer = Color(0xFF40000F),

    error = Color(0xFFC8003C),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD9),
    onErrorContainer = Color(0xFF410008),

    background = Color(0xFFFFF8E0),
    onBackground = Color(0xFF162B4E),
    surface = Color(0xFFFFF8E0),
    onSurface = Color(0xFF162B4E),
    surfaceVariant = Color(0xFFFFF1B8),
    onSurfaceVariant = Color(0xFF4B5E7A),
    surfaceTint = Color(0xFF0062CC),
    inverseSurface = Color(0xFF2A3348),
    inverseOnSurface = Color(0xFFFFF8E0),

    surfaceContainerLowest = Color(0xFFFFFFFF), // Tarjetas blancas
    surfaceContainerLow = Color(0xFFFFFCF0),
    surfaceContainer = Color(0xFFFFF6DA),       // NavigationBar
    surfaceContainerHigh = Color(0xFFFFF1C9),   // Diálogos, rieles de progreso
    surfaceContainerHighest = Color(0xFFFFEBB0),
    surfaceDim = Color(0xFFF0E6C4),
    surfaceBright = Color(0xFFFFFDF5),

    outline = Color(0xFF64748B),                // Borde de todo lo tocable (3:1 mínimo)
    outlineVariant = Color(0xFFE6DCB4),         // Divisores decorativos
    scrim = Color(0xFF000000),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA9C7FF),
    onPrimary = Color(0xFF003063),
    primaryContainer = Color(0xFF00468F),
    onPrimaryContainer = Color(0xFFD6E3FF),
    secondary = Color(0xFFE6C200),
    onSecondary = Color(0xFF3A3000),
    secondaryContainer = Color(0xFF534600),
    onSecondaryContainer = Color(0xFFFFE36E),
    tertiary = Color(0xFFFFB2BE),
    onTertiary = Color(0xFF66001F),
    tertiaryContainer = Color(0xFF91002F),
    onTertiaryContainer = Color(0xFFFFD9DE),
    error = Color(0xFFFFB3B1),
    onError = Color(0xFF680014),
    errorContainer = Color(0xFF930026),
    onErrorContainer = Color(0xFFFFDAD9),
    background = Color(0xFF121A2B),
    onBackground = Color(0xFFE9ECF5),
    surface = Color(0xFF121A2B),
    onSurface = Color(0xFFE9ECF5),
    surfaceVariant = Color(0xFF2E3A50),
    onSurfaceVariant = Color(0xFFC2CADB),
    outline = Color(0xFF8C97AB),
    outlineVariant = Color(0xFF3A465C),
    surfaceContainerLowest = Color(0xFF0C1322),
    surfaceContainerLow = Color(0xFF182234),
    surfaceContainer = Color(0xFF1C2639),
    surfaceContainerHigh = Color(0xFF263144),
    surfaceContainerHighest = Color(0xFF313C50),
)

// Formas M3: campos 4, chips 8, cards 16 (large), diálogos 28 (extra-large). Botones van redondos por defecto.
val GeoShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false, // Apagado: la marca manda sobre el color dinámico del sistema
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val animatorDurationScale = remember(context) {
        runCatching {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            )
        }.getOrDefault(1f)
    }
    val motionScheme = if (animatorDurationScale == 0f) {
        MotionScheme.standard()
    } else {
        MotionScheme.expressive()
    }

    MaterialExpressiveTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        motionScheme = motionScheme,
        typography = Typography,
        shapes = GeoShapes,
        content = content,
    )
}
