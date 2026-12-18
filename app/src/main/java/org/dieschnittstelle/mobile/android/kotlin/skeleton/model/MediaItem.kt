package org.dieschnittstelle.mobile.android.kotlin.skeleton.model

import kotlin.random.Random


val titles = listOf("lorem", "ipsum", "bla bla", "keks")
val dims = listOf(50, 100, 150, 200, 300, 500)

fun generateRandomItem(): MediaItem {
    val title = titles.get(Random.nextInt(0, titles.size))
    val width = dims.get(Random.nextInt(0, dims.size))
    val height = dims.get(Random.nextInt(0, dims.size))

    return MediaItem(title, "https:picsum.photos/$width/$height")

}

class MediaItem(var title: String, var src: String) {
    var added = System.currentTimeMillis()

    override fun toString(): String {
        return "Mediaitem($title, $src, $added)"
    }
}

