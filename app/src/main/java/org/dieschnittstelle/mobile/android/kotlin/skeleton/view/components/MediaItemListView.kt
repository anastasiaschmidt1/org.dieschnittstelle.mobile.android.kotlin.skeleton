package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem


@Composable
fun MediaItemListView(
    mediaItems: MutableList<MediaItem>,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaItemListView"
    Log.i(logger, "recomposing for list with ${mediaItems.size} items")
    LazyColumn(modifier = modifier) {
        Log.i("LazyColumn", "recomposing for list with ${mediaItems.size} items")
        itemsIndexed(mediaItems) { index, item ->
            val updatedState = mutableStateOf(false)
            MediaItemView(
                item,
                updatedState,
                onSelect = { item ->
                    item.title += (" " + item.title)
                    updatedState.value = true
                    Log.i(logger, "modified myItem to: $item")

                },
                onSelectOptions = { item ->
                    Log.i(logger, "will remove element from list: ${item}")
                    mediaItems.remove(item)
                },
            )
            if (index < mediaItems.lastIndex) {
                HorizontalDivider()
            }
        }
    }
}

