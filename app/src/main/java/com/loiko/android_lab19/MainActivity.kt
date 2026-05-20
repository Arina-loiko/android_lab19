package com.loiko.android_lab19

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.loiko.android_lab19.ui.theme.Android_lab19Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_lab19Theme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "book_list") {
                    composable("book_list") {
                        BookListScreen(navController = navController)
                    }
                    composable("book_detail/{bookId}") { backStackEntry ->
                        val bookId = backStackEntry.arguments?.getString("bookId")?.toIntOrNull() ?: 0
                        BookDetailScreen(navController = navController, bookId = bookId)
                    }
                }
            }
        }
    }
}
