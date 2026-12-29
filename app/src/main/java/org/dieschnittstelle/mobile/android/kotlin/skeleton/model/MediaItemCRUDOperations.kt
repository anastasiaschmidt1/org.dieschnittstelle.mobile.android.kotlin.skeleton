package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Room
import androidx.room.Update
import androidx.room.Database
import androidx.room.RoomDatabase

interface MediaItemCRUDOperations {
    fun createItem(item: MediaItem): MediaItem
    fun updateItem(item: MediaItem): Boolean
    fun deleteItem(item: MediaItem): Boolean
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
        return true
    }

    override fun deleteItem(item: MediaItem): Boolean {
        mediaItemsStateList.remove(item)
        return true;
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

class LocalDatabaseMediaItemCRUDOperationsImpl(context: Context) : MediaItemCRUDOperations {


    val mediaItemsStateList = mutableStateListOf<MediaItem>()

    val db = Room.databaseBuilder(context, MediaItemSQLiteDatabase::class.java, "mediaitem-db").build()


    val crudOperations: RoomSQLiteAccessInterfaceForMediaItem = db.getDao();


    override fun createItem(item: MediaItem): MediaItem {
        // call create on the database
        val id = crudOperations.create(item)
        item.id = id

        // than update the state for triggering ui update
        mediaItemsStateList.add(item)
        return item;
    }

    override fun updateItem(item: MediaItem): Boolean {
        // call update on the database
        crudOperations.update(item)
        // than update the state for triggering ui update
        val posOfUpdatedItem = mediaItemsStateList.indexOf(item)
        mediaItemsStateList[posOfUpdatedItem] = MediaItem(item.title, item.src)
        mediaItemsStateList[posOfUpdatedItem].added = item.added
        return true;
    }

    override fun deleteItem(item: MediaItem): Boolean {
        // call delete on the database
        crudOperations.delete(item)
        // than update the state for triggering ui update
        mediaItemsStateList.remove(item)
        return true;
    }

    override fun readAllItems(): MutableList<MediaItem> {

        // Thread.sleep(3000)

        if (mediaItemsStateList.isEmpty()) {
            // call readAll on the database
            val allItems = crudOperations.readAll()
            mediaItemsStateList.addAll(allItems)
        }

        // than update the state for triggering ui update
        return mediaItemsStateList;
    }

    override fun getAllItems(): MutableList<MediaItem> {
        //  return the current state object
        return mediaItemsStateList;
    }
}

@Dao
interface RoomSQLiteAccessInterfaceForMediaItem {
    @Insert
    fun create(item: MediaItem): Long

    @Update
    fun update(item: MediaItem)

    @Delete
    fun delete(item: MediaItem)

    @Query("SELECT * FROM MediaItem")
    fun readAll(): List<MediaItem>
}

@Database(entities = [MediaItem::class], version = 1)
abstract class MediaItemSQLiteDatabase : RoomDatabase() {
    abstract fun getDao(): RoomSQLiteAccessInterfaceForMediaItem
}

// when using room:
// 1. which data shall be persisted in the db? -> Entity
// 2. which operations do we need to call on the db for these data? -> dao interface
// 3. which concrete db shall provide us the data and the operations? -> database class
