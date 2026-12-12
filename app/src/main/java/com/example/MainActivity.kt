package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.BreedsScreen
import com.example.ui.screens.GuideScreen
import com.example.ui.screens.SanctuaryScreen
import com.example.ui.theme.RatTheme
import com.example.viewmodel.RatSanctuaryViewModel

const val ROUTE_SANCTUARY = "sanctuary"
const val ROUTE_BREEDS = "breeds"
const val ROUTE_GUIDE = "guide"

private data class RatDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val RatDestinations = listOf(
    RatDestination(
        route = ROUTE_SANCTUARY,
        labelRes = R.string.nav_sanctuary,
        selectedIcon = Icons.Filled.Pets,
        unselectedIcon = Icons.Outlined.Pets,
        testTag = "nav_sanctuary"
    ),
    RatDestination(
        route = ROUTE_BREEDS,
        labelRes = R.string.nav_breeds,
        selectedIcon = Icons.Filled.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        testTag = "nav_breeds"
    ),
    RatDestination(
        route = ROUTE_GUIDE,
        labelRes = R.string.nav_guide,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_guide"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RatTheme {
                RatApp()
            }
        }
    }
}

@Composable
fun RatApp(
    viewModel: RatSanctuaryViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_SANCTUARY

    fun navigateTo(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        RatDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        RatDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_SANCTUARY,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(ROUTE_SANCTUARY) {
                        SanctuaryScreen(
                            uiState = uiState,
                            onBoopNose = viewModel::boopNose,
                            onScritchEars = viewModel::scritchEars,
                            onTickleBelly = viewModel::tickleBelly,
                            onFeedTreat = viewModel::feedTreat,
                            onPerformAction = viewModel::performAction,
                            onSelectVariety = viewModel::selectVariety,
                            onRenameCompanion = viewModel::renameCompanion,
                            onNextFact = viewModel::nextFact
                        )
                    }
                    composable(ROUTE_BREEDS) {
                        BreedsScreen(
                            uiState = uiState,
                            onCategorySelect = viewModel::setBreedCategory,
                            onSearchQueryChange = viewModel::setBreedSearchQuery,
                            onBreedClick = viewModel::openBreedDetail,
                            onBringToSanctuary = { variety ->
                                viewModel.selectVariety(variety)
                                navigateTo(ROUTE_SANCTUARY)
                            }
                        )
                    }
                    composable(ROUTE_GUIDE) {
                        GuideScreen(
                            uiState = uiState,
                            onSectionSelect = viewModel::setGuideSection,
                            onPantryQueryChange = viewModel::setPantryQuery,
                            onPantrySafetyFilter = viewModel::setPantrySafetyFilter
                        )
                    }
                }
            }
        }
    }
}
