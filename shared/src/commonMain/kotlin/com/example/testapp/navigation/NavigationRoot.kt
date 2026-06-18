package com.example.testapp.navigation

import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneScope
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.testapp.screens.FavoriteScreen
import com.example.testapp.screens.HomeScreen
import com.example.testapp.screens.PostDetailScreen
import com.example.testapp.screens.Settings


//@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {


    val navigationState = rememberNavigationState(
        startRoute = Route.Home,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )


    val navigator = remember {
        Navigator(navigationState)
    }

    Scaffold(modifier = Modifier.fillMaxSize(),
        bottomBar = {

            BottomAppBar(modifier = Modifier){

                TOP_LEVEL_DESTINATIONS.forEach { (key, data) ->

                    NavigationBarItem(
                        selected = key == navigationState.topLevelRoute,
                        label = { Text(data.title) },
                        onClick = {
                            navigationState.topLevelRoute = key
                        },
                        icon = {
                            Icon(imageVector = data.icon, contentDescription = data.title)
                        }
                    )

                }

            }

        }) { innerPadding ->




        NavDisplay(modifier = Modifier.fillMaxSize().padding(innerPadding),
//            sceneStrategies = listOf(listDetailStrategy,),
            onBack = {
                navigator.goBack()
            },
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.Home>(
//                        metadata = ListDetailSceneStrategy.listPane()
                    ) {
                        HomeScreen(
                            onClick = {
                                navigator.navigate(Route.PostDetail(it))
                            },
                            modifier = Modifier)
                    }
                    entry<Route.Favorite>(
//                        metadata = ListDetailSceneStrategy.listPane()
                    ) {
                        FavoriteScreen(
                            onClick = {
                                navigator.navigate(Route.PostDetail(it))
                            },
                            modifier = Modifier)
                    }
                    entry<Route.Settings> {
                        Settings(modifier = Modifier)
                    }
                    entry<Route.PostDetail>(
//                        metadata = ListDetailSceneStrategy.detailPane()
                    ) { route ->
                        PostDetailScreen(post = route.post)

                    }
                }
            )
        )


    }
}