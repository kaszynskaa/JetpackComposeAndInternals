@file:OptIn(ExperimentalAnimationGraphicsApi::class, ExperimentalTime::class)

package dev.jorgecastillo.compose.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.graphics.ExperimentalAnimationGraphicsApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.jorgecastillo.compose.app.ui.composables.NamePlate
import dev.jorgecastillo.compose.app.ui.theme.ComposeAndInternalsTheme
import kotlin.time.ExperimentalTime

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Box(Modifier.padding(16.dp)) {
                Box(
                    Modifier
                        .circledRainbowBorder(12f)
                        .padding(36.dp)
                ) {
                    Text("Hey")
                }
            }
        }
    }

    fun Modifier.circledRainbowBorder(strokeWidth: Float): Modifier =
        drawWithContent {

            val radius = size.minDimension / 2f
            val stroke = Stroke(width = strokeWidth)

            // White circle background
            drawCircle(
                color = Color.White,
                radius = radius
            )

            // Draw the original content
            drawContent()

            // Rainbow (gradient) circle border
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(Color.Magenta, Color.Cyan)
                ),
                radius = radius - strokeWidth / 2f,
                style = stroke
            )
        }

    @Preview
    @Composable
    private fun CircledRainbowBorderPreview() {
        ComposeAndInternalsTheme {
            Box(Modifier.padding(16.dp)) {
                Box(Modifier.circledRainbowBorder(12f).padding(36.dp)) {
                    Text("Hey")
                }
            }
        }
    }
}
