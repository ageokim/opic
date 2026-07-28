package com.kimminchul.opic.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.kimminchul.opic.core.designsystem.StubScreen
import com.kimminchul.opic.feature.expression.ExpressionDetailScreen
import com.kimminchul.opic.feature.expression.ExpressionListScreen
import com.kimminchul.opic.feature.home.HomeScreen
import com.kimminchul.opic.feature.knowledge.KnowledgeListScreen
import com.kimminchul.opic.feature.knowledge.NoteDetailScreen
import com.kimminchul.opic.feature.settings.SettingsScreen

@Composable
fun OpicNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier,
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onOpenExpressions = { navController.navigate(ExpressionListRoute) },
                onOpenNotes = { navController.navigate(KnowledgeListRoute) },
                onOpenSettings = { navController.navigate(SettingsRoute) },
            )
        }
        composable<ExpressionListRoute> {
            ExpressionListScreen(onOpen = { id -> navController.navigate(ExpressionDetailRoute(id)) })
        }
        composable<ExpressionDetailRoute> { ExpressionDetailScreen() }

        composable<PracticeHubRoute> { StubScreen("연습", "말하기·MP 드릴은 P2에서 제공됩니다.") }
        composable<ScriptsRoute> { StubScreen("대본", "아이디어 뱅크·영화 대본은 P4에서 제공됩니다.") }

        composable<KnowledgeListRoute> {
            KnowledgeListScreen(onOpen = { id -> navController.navigate(NoteDetailRoute(id)) })
        }
        composable<NoteDetailRoute> { NoteDetailScreen() }

        composable<SettingsRoute> { SettingsScreen() }
    }
}
