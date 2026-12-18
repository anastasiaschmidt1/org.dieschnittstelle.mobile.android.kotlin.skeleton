package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

interface MediaItemCRUDOperations {
    fun createItem(item: MediaItem): MediaItem
    fun updateItem(item: MediaItem): Boolean
    fun deleteItem(id: Long)
    fun readAllItems(): List<MediaItem>
}

class SimpleMediaItemCRUDOperationsImpl : MediaItemCRUDOperations {
    override fun createItem(item: MediaItem): MediaItem {
        TODO("Not yet implemented")
    }

    override fun updateItem(item: MediaItem): Boolean {
        TODO("Not yet implemented")
    }

    override fun deleteItem(id: Long) {
        TODO("Not yet implemented")
    }

    override fun readAllItems(): List<MediaItem> {
        TODO("Not yet implemented")
    }

}
