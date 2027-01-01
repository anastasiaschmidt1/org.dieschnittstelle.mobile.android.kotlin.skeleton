package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.random.Random

val titles = listOf("lorem", "ipsum", "bla bla", "keks")
val dims = listOf(50, 100, 150, 200, 300, 500)

// [BAS3.2] Lass das Titelfeld bei neuen Einträgen leer und zeige beim Bearbeiten den bisherigen Titel.
fun generateRandomItem(): MediaItem {
    val title = titles.get(Random.nextInt(0, titles.size))
    val width = dims.get(Random.nextInt(0, dims.size))
    val height = dims.get(Random.nextInt(0, dims.size))

    return MediaItem(title, "https:picsum.photos/$width/$height")
}

// [BAS1.1
// Datenmodell: MediaItem Objekte verfügen über die folgenden Attribute: Titel, Bildquelle, Erstellungsdatum
// @Entity kennzeichnet für Room eine Klasse als DB-Entität
@Entity
class MediaItem(
    var title: String, var src: String,
) {
    @PrimaryKey(autoGenerate = true)
    var id = 0L

    var added = System.currentTimeMillis()

    override fun toString(): String {
        return "MediaItem($title, $src, $added)"
    }
}

