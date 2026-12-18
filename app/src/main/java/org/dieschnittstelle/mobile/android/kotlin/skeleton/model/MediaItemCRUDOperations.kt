package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import androidx.compose.runtime.mutableStateListOf

interface MediaItemCRUDOperations {
    fun createItem(item: MediaItem): MediaItem
    fun updateItem(item: MediaItem): Boolean
    fun deleteItem(id: Long)
    fun readAllItems(): MutableList<MediaItem>
    fun getAllItems(): MutableList<MediaItem>

}

class SimpleMediaItemCRUDOperationsImpl : MediaItemCRUDOperations {

    val mediaItemsStateList = mutableStateListOf<MediaItem>()

    override fun createItem(item: MediaItem): MediaItem {
        mediaItemsStateList.add(item);
        return item;
    }

    override fun updateItem(item: MediaItem): Boolean {
        TODO("Not yet implemented")
    }

    override fun deleteItem(id: Long) {
        TODO("Not yet implemented")
    }

    override fun readAllItems(): MutableList<MediaItem> {
        val mediaItems = MutableList(5) { generateRandomItem() }
        mediaItemsStateList.addAll(mediaItems);

        return mediaItemsStateList;
    }

    override fun getAllItems(): MutableList<MediaItem> {
        return mediaItemsStateList
    }

}
