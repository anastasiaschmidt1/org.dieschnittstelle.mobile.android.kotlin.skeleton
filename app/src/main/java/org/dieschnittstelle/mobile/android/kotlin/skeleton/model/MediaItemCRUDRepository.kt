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

// Das ViewModel greift über diese Schnittstelle auf die Daten zu. [Kommentar KI-generiert]
// [BAS1.3] Führe alle Lese- und Schreibvorgänge in der lokalen Datenbank aus.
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

    // createItem übernimmt die von Room vergebene ID in das Objekt. [Kommentar KI-generiert]
    // [BAS3.8] Speichere beim Erstellen einen neuen Eintrag in der Datenbank.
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

// Room erzeugt aus den DAO-Methoden den Code für den Datenbankzugriff. [Kommentar KI-generiert]
// [BAS1.3] Ermögliche das Anlegen, Lesen, Ändern und Löschen lokaler Einträge.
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
