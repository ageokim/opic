package com.kimminchul.opic.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import kotlin.reflect.KClass

private data class Tab(
    val route: Any,
    val routeClass: KClass<*>,
    val label: String,
    val icon: ImageVector,
)

private val tabs = listOf(
    Tab(HomeRoute, HomeRoute::class, "홈", Icons.Filled.Home),
    Tab(PracticeHubRoute, PracticeHubRoute::class, "연습", Icons.Filled.Mic),
    Tab(ScriptsRoute, ScriptsRoute::class, "대본", Icons.Filled.Description),
    Tab(KnowledgeListRoute, KnowledgeListRoute::class, "노트", Icons.AutoMirrored.Filled.MenuBook),
    Tab(SettingsRoute, SettingsRoute::class, "더보기", Icons.Filled.Settings),
)

@Composable
fun BottomNavBar(navController: NavController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar {
        tabs.forEach { tab ->
            val selected = currentDestination?.hasRoute(tab.routeClass) == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    // 현재 백스택에 이 탭이 이미 있으면 그 위 화면들만 걷어낸다
                    // (flat 그래프에서 save/restore가 방금 저장한 스택을 되살려
                    //  "탭을 눌러도 상세에 머무는" 함정을 피하기 위함).
                    val popped = navController.popBackStack(tab.route, inclusive = false)
                    if (!popped) {
                        navController.navigate(tab.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
            )
        }
    }
}
