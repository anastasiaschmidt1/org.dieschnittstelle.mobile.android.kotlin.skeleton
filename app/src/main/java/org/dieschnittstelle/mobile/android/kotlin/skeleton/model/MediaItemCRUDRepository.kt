package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update

interface MediaItemCRUDRepository {

    fun createItem(item: MediaItem): MediaItem
    fun updateItem(item: MediaItem): Boolean
    fun deleteItem(item: MediaItem): Boolean
    fun readAllItems(): List<MediaItem>
}

class MediaItemRepositoryImpl(
    context: Context,
) : MediaItemCRUDRepository {

    val db = Room.databaseBuilder(
        context.applicationContext,
        MediaItemSQLiteDatabase::class.java,
        "mediaitem-db",
    ).build()

    val crudOperations: RoomSQLiteAccessInterfaceForMediaItem =
        db.getDao()

    override fun createItem(item: MediaItem): MediaItem {
        val id = crudOperations.create(item)
        item.id = id
        return item
    }

    override fun updateItem(item: MediaItem): Boolean {
        crudOperations.update(item)
        return true
    }

    override fun deleteItem(item: MediaItem): Boolean {
        crudOperations.delete(item)
        return true
    }

    override fun readAllItems(): List<MediaItem> {
        return crudOperations.readAll()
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
