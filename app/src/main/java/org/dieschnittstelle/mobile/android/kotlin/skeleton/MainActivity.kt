package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.LocalDatabaseMediaItemCRUDOperationsImpl
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.SimpleMediaItemCRUDOperationsImpl
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaDetailview
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaOverview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("MainActivity", "oncreate() has been called")

        val mediaItemsCRUDOperations = LocalDatabaseMediaItemCRUDOperationsImpl(this)

        enableEdgeToEdge()
        setContent {
            MADDemoTheme {
                //MediaOverview(mediaItemsCRUDOperations)
                MediaDetailview()
            }
        }
    }
}

