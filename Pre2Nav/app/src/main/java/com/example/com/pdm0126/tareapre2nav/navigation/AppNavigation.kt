package com.example.com.pdm0126.tareapre2nav.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import com.example.com.pdm0126.tareapre2nav.view.PostDetailScreen
import com.example.com.pdm0126.tareapre2nav.view.PostListScreen
import com.example.com.pdm0126.tareapre2nav.view.PostViewModel

// 1. EL PARAGUAS (Sealed Interface): Agrupa nuestras rutas en una sola "familia"
@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object PostList : Route

    @Serializable
    data class PostDetail(val postId: Int, val postTitle: String, val postBody: String) : Route
}

@Composable
fun AppNavigation() {
    val postViewModel: PostViewModel = viewModel()

    // 2. EL BACKSTACK ESTRICTO: Le decimos que esta lista es exclusiva para la familia "Route"
    val backStack = rememberNavBackStack(Route.PostList)

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {

            // --- Pantalla Principal ---
            entry<Route.PostList> {
                PostListScreen(
                    viewModel = postViewModel,
                    onNavigateToDetail = { id, title, body ->
                        // Ahora Kotlin reconoce que estamos metiendo un miembro de la familia Route. ¡El .add funcionará!
                        backStack.add(
                            Route.PostDetail(postId = id, postTitle = title, postBody = body)
                        )
                    }
                )
            }

            // --- Pantalla Detalle ---
            entry<Route.PostDetail> { route ->
                PostDetailScreen(
                    id = route.postId,
                    title = route.postTitle,
                    body = route.postBody,
                    onNavigateBack = { if (backStack.isNotEmpty()) backStack.removeAt(backStack.lastIndex) }
                )
            }

        }
    )
}