package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateListOf
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.MediaOverview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mediaItems = MutableList(5) { generateRandomItem() }
        val mediaItemsStateList = mutableStateListOf<MediaItem>();
        mediaItemsStateList.addAll(mediaItems)

        enableEdgeToEdge()
        setContent {
            MADDemoTheme {
                MediaOverview(mediaItemsStateList)
            }
        }
    }
}

