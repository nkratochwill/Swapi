package org.swapi.core.designsystem.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.random.Random

@Composable
fun AnimatedStarBackground(
    modifier: Modifier = Modifier,
    starSize: Int = 1000,
    starColor: Color = MaterialTheme.colorScheme.primary
) {
    val starList = remember {
        List(starSize) {
            Star(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                speed = Random.nextFloat() * 10F,
                radius = Random.nextFloat() * 5F,
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition()

    val state by infiniteTransition.animateFloat(
        initialValue = 0F,
        targetValue = 1F,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 600000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        starList.forEach {
            val x = ((state * it.speed) + it.x) % 1F
            val y = ((state * it.speed * 0.25F) + it.y) % 1F

            drawCircle(
                color = starColor.copy(alpha = 0.5F + Random.nextFloat()),
                radius = it.radius,
                center = Offset(
                    x = size.width * x, y = size.height * y
                )
            )
        }
    }
}

private data class Star(
    val x: Float, val y: Float, val speed: Float, val radius: Float
)