@file:OptIn(ExperimentalMaterial3WindowSizeClassApi::class)

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.rememberNavController
import navigation.SwapiNavHost
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import org.swapi.core.designsystem.component.AnimatedStarBackground
import org.swapi.core.designsystem.component.LocalSwapiScaffoldPaddingValues
import org.swapi.core.designsystem.theme.SwapiTheme
import org.swapi.core.network.di.networkModule
import org.swapi.feature.home.di.homeModule
import swapi.composeapp.generated.resources.Res
import swapi.composeapp.generated.resources.star_wars
import androidx.compose.ui.unit.dp

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(homeModule, networkModule)
    }) {
        val navController = rememberNavController()
        SwapiTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AnimatedStarBackground()
                    Icon(
                        painter = painterResource(Res.drawable.star_wars),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .alpha(0.1f)
                    )

                    Scaffold(
                        containerColor = Color.Transparent,
                    ) {
                        CompositionLocalProvider(LocalSwapiScaffoldPaddingValues provides it) {
                            SwapiNavHost(navController)
                        }
                    }
                }
            }
        }
    }
}
