package org.example.movies_data_app.Theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val localCustomColors = staticCompositionLocalOf {
    CustomColorScheme(
        background = dark_background,
        cardColor = dark_cardBackground,
        iconColor = dark_cardBackground,
        primaryText = dark_textPrimary,
        secondaryText = dark_textSecondary,
        elevationColor = dark_elevation,
    )
}
val localTypography = staticCompositionLocalOf {
    customTypography
}
val myShapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(12.dp)
)

data class CustomColorScheme(
    val background:Color,
    val cardColor: Color,
    val iconColor : Color,
    val primaryText: Color,
    val secondaryText: Color,
    val blueButton: Color = Color(0xFF0285FF),
    val elevationColor: Color
)

data class CustomTypo(
    val large : TextStyle,
    val medium : TextStyle,
    val small : TextStyle
)

val customTypography = CustomTypo(
    large = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    ),
    medium = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Medium
    ),
    small = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    )
)

private val darkColorTheme = CustomColorScheme(
    background = dark_background,
    cardColor = dark_cardBackground,
    iconColor = cardBackground,
    primaryText = dark_textPrimary,
    secondaryText = dark_textSecondary,
    elevationColor = dark_elevation
)

private val lightColorTheme = CustomColorScheme(
    background = light_background,
    cardColor = cardBackground,
    iconColor = dark_cardBackground,
    primaryText = textPrimary,
    secondaryText = textSecondary,
    elevationColor = light_elevation
)


private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    secondary = Secondary,
    onSecondary = OnSecondary,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    tertiary = Tertiary,
    onTertiary = OnTertiary,
    background = light_background,
)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    secondary = Secondary,
    onSecondary = OnSecondary,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    tertiary = Tertiary,
    onTertiary = OnTertiary,
    background = dark_background,
)




@Composable
fun customTheme(darkTheme: Boolean = isSystemInDarkTheme(),content: @Composable () -> Unit){


    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

   val colors = when{
       darkTheme -> darkColorTheme
       else -> lightColorTheme
   }


    CompositionLocalProvider(localCustomColors provides colors,
        localTypography provides customTypography
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = myShapes,
            content = content
        )
    }

}