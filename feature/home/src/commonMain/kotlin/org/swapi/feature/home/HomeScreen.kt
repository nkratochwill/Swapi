package org.swapi.feature.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import org.swapi.feature.home.uistate.HomeScreenUiState
import org.swapi.core.network.Resource
import org.swapi.core.designsystem.component.SwapiErrorComposable
import org.swapi.core.designsystem.component.LocalSwapiScaffoldPaddingValues

@Composable
fun HomeRoute(
    homeViewModel: HomeViewModel = koinViewModel()
) {
    val resourceHomeScreenUiState by homeViewModel.homeScreenUiStateFlow.collectAsStateWithLifecycle()
    AnimatedContent(
        targetState = resourceHomeScreenUiState
    ) {
        when (it) {
            is Resource.Success -> {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    HomeScreen(it.data)
                }
            }

            is Resource.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) {
                    SwapiErrorComposable(
                        errorText = it.error, onClick = { homeViewModel.fetchData() })
                }
            }
        }
    }
}

@Composable
fun HomeScreen(homeScreenUiState: HomeScreenUiState) {
    val scaffoldPadding = LocalSwapiScaffoldPaddingValues.current
    val planets = homeScreenUiState.planetCollection.results.toList()
    val pagerState = rememberPagerState(pageCount = { planets.size })

    LazyColumn(
        contentPadding = scaffoldPadding
    ) {
        item {
            Text(
                text = "Planets",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalPager(
                state = pagerState,
            ) {
                PlanetItem(planet = planets[it])
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        item {
            Text(
                text = "Movies",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        homeScreenUiState.movieCollection.results.forEach {
            item {
                MovieItem(it)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
