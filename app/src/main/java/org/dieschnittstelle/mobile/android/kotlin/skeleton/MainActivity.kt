package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.LocalDatabaseMediaItemCRUDOperationsImpl
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.SimpleMediaItemCRUDOperationsImpl
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaDetailview
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaOverview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val logger = "MainActivity"
        Log.i(logger, "oncreate() has been called")

        val mediaItemsCRUDOperations = LocalDatabaseMediaItemCRUDOperationsImpl(this)

        enableEdgeToEdge()
        setContent {
            // 1. nav controller allows to bring about navigation behaviour (forward/backward)
            val navController = rememberNavController()
            MADDemoTheme {
                // 2. NavHost composable: declaration of the views between which navigation shall be possible
                // and provision of an identifier for each view

                NavHost(navController = navController, startDestination = "overview") {
                    // views between which navigation shall be possible will be specigied via the function composable()
                    composable("overview") {
                        MediaOverview(mediaItemsCRUDOperations, navController)
                    }
                    composable("detailview/{itemId}") { backStackEntry ->
                        val itemIdAsString = backStackEntry.arguments?.getString("itemId")
                        Log.i(logger, "passing id of selected item to detailview: $itemIdAsString")
                        val itemIdAsLong = itemIdAsString!!.toLong()
                        MediaDetailview(itemIdAsLong, mediaItemsCRUDOperations, navController)
                    }
                }
            }
        }
    }
}
