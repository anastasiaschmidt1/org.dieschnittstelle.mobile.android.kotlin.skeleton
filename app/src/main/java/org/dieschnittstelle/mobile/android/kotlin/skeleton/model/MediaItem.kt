package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.random.Random

val titles = listOf(
    "xs",
    "Titel kurz",
    "ein mittellanger Beispieltitel",
    "Donaudampfschifffahrtsgesellschaftskapitän",
    "Das hier ist ein sehr sehr langer Titel, fast schon unnötig lang, aber gut zum Testen",
    "Lorem-Ipsum-Titel",
    "Titel 0, 12, 345,6789",
    "ALLES IN GROSSBUCHSTABEN",
    "qqqqqqqqqqqq",
    "WiesiehtesdennmitUmbrüchenaus??",
    "Ich m@g \$onderz€ichen & benutze sie zu 100 %! #Spaß :) | + * = ?!",
)
val dims = listOf(300, 500, 800, 1200, 1800)

// [BAS3.2] Lass das Titelfeld bei neuen Einträgen leer und zeige beim Bearbeiten den bisherigen Titel.
fun generateRandomItem(): MediaItem {
    val title = titles.get(Random.nextInt(0, titles.size))
    val width = dims.get(Random.nextInt(0, dims.size))
    val height = dims.get(Random.nextInt(0, dims.size))

    return MediaItem(title, "https:picsum.photos/$width/$height")
}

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

