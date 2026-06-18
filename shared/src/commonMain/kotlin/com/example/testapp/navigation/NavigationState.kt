package com.example.testapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecorator
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.SaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.savedstate.compose.serialization.serializers.MutableStateSerializer
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlin.collections.flatMap


class NavigationState(
    val startRoute : NavKey,
    topLevelRoute : MutableState<NavKey>,
    val backStacks : Map<NavKey, NavBackStack<NavKey>>
) {

    var topLevelRoute by topLevelRoute

    val backStackInUse : List<NavKey>
    get() = if(startRoute == topLevelRoute){
        listOf(startRoute)
    }else{
        listOf(startRoute, topLevelRoute)
    }
}


@Composable
fun rememberNavigationState(
    startRoute: NavKey,
    topLevelRoutes : Set<NavKey>,
) : NavigationState{

    val topLevelRoute = rememberSerializable(
        startRoute,
        topLevelRoutes,
        serializer = MutableStateSerializer(PolymorphicSerializer(NavKey::class)),
        configuration = ConfigSerializable,
    ){
        mutableStateOf(startRoute)
    }

    val backStacks = topLevelRoutes.associateWith { key ->
        rememberNavBackStack(
            configuration = ConfigSerializable,
            key
        )
    }

    return remember(startRoute, topLevelRoutes){
        NavigationState(
            startRoute = startRoute,
            topLevelRoute = topLevelRoute,
            backStacks = backStacks
        )
    }

}




@Composable
fun NavigationState.toEntries(
    entryProvider : (NavKey) -> NavEntry<NavKey>
) : SnapshotStateList<NavEntry<NavKey>>{


    val decoratedEntries = backStacks.mapValues { (_, stack) ->

        val decorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
            rememberViewModelStoreNavEntryDecorator()
        )

        rememberDecoratedNavEntries(
            backStack = stack,
            entryDecorators = decorators,
            entryProvider = entryProvider

        )
    }

    return backStackInUse
        .flatMap { decoratedEntries[it] ?:emptyList() }
        .toMutableStateList()

}





 val ConfigSerializable = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(Route.Home::class, Route.Home.serializer())
            subclass(Route.Favorite::class, Route.Favorite.serializer())
            subclass(Route.Settings::class, Route.Settings.serializer())
            subclass(Route.PostDetail::class, Route.PostDetail.serializer())
        }
    }
}