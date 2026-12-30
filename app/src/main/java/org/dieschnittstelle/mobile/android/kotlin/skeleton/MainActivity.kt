package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemRepositoryImpl
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaDetailview
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaOverview
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val logger = "MainActivity"
        Log.i(logger, "oncreate() has been called")

        val mediaItemRepository = MediaItemRepositoryImpl(this)

        val mediaItemSharedViewModel: MediaItemSharedViewModel by viewModels {
            MediaItemSharedViewModel.factory(mediaItemRepository)
        }

        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()

            MADDemoTheme {
                NavHost(
                    navController = navController,
                    // startDestination = "detailview/-1",
                    startDestination = "overview",

                    ) {
                    composable("overview") {
                        MediaOverview(
                            mediaItemSharedViewModel,
                            navController,
                        )
                    }

                    composable("detailview/{itemId}") { backStackEntry ->
                        val itemIdAsString =
                            backStackEntry.arguments?.getString("itemId")

                        val itemIdAsLong = itemIdAsString!!.toLong()

                        MediaDetailview(
                            itemIdAsLong,
                            mediaItemSharedViewModel,
                            navController,
                        )
                    }
                }
            }
        }
    }
}
