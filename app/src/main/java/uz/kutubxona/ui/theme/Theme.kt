package uz.kutubxona.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Light = lightColorScheme(
    primary = Color(0xFF6C3DF5),
    background = Color(0xFFF0EBFA),
    surface = Color(0xFFF0EBFA),
)
private val Dark = darkColorScheme(
    primary = Color(0xFFB69CFF),
)

@Composable
fun KutubxonaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) Dark else Light,
        content = content,
    )
}
