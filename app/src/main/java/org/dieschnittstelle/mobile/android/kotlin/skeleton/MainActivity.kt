package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mediaItems = MutableList(5) { generateRandomItem() }
        val mediaItemsStateList = mutableStateListOf<MediaItem>();
        mediaItemsStateList.addAll(mediaItems)

        enableEdgeToEdge()
        setContent {
            MADDemoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FloatingActionButton(
                            {
                                val newItem = generateRandomItem()
                                Log.i("FloatingActionButton", "adding new element to the list $newItem")
                                mediaItemsStateList.add(newItem)
                            },
                        )
                        {
                            Icon(
                                imageVector = Icons.Default.Add,
                                "Add ne item",
                                modifier = Modifier.size(50.dp),
                            )
                        }
                    },

                    ) { innerPadding ->
                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        itemsIndexed(mediaItemsStateList) { index, item ->
                            MediaItemView(item)
                            if (index < mediaItemsStateList.lastIndex) {
                                HorizontalDivider()
                            }
                        }
                    }
                    /*
                    Greeting(
                        name = "MAD WS26",
                        modifier = Modifier.padding(innerPadding)
                    )
                     */

                }
            }
        }
    }
}

val titles = listOf("lorem", "ipsum", "bla bla", "keks")
val dims = listOf(50, 100, 150, 200, 300, 500)

fun generateRandomItem(): MediaItem {
    val title = titles.get(Random.nextInt(0, titles.size))
    val width = dims.get(Random.nextInt(0, dims.size))
    val height = dims.get(Random.nextInt(0, dims.size))

    return MediaItem(title, "https:picsum.photos/$width/$height")

}

// Datenmodell mit Titel, Bildquelle, Erstellungsdatum (1)
class MediaItem(var title: String, var src: String) {
    var added = System.currentTimeMillis()

    override fun toString(): String {
        return "Mediaitem($title, $src, $added)"
    }
}

@Composable
fun MediaItemView(myItemObj: MediaItem, modifier: Modifier = Modifier) {
    val logger = "MediaItemView"

    // var myItem by STATE -> STATE.getValue()
    var myItem by remember { mutableStateOf(myItemObj) }
    Log.i(logger, "recomposing for: ${myItem}")


    Row(modifier = modifier.padding(0.dp, 5.dp, 0.dp, 5.dp), verticalAlignment = Alignment.CenterVertically) {
        AsyncImage(
            model = myItem.src,
            contentDescription = myItem.title,
            modifier = Modifier
                .width(100.dp)
                .height(100.dp),
            contentScale = ContentScale.FillBounds,
        );
        Spacer(Modifier.width(20.dp));
        Column(modifier = Modifier.weight(1f)) {
            Text(text = myItem.title, fontSize = 30.sp);
            Text(
                text = SimpleDateFormat("dd.MMMM.yyyy HH:mm", Locale.GERMANY)
                    .format(Date(myItem.added)),
                fontSize = 15.sp,
            )
        }
        IconButton(
            onClick = {
                myItem = generateRandomItem()
                Log.i(logger, "modified myItem to: $myItem")
            },
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Options",
                tint = Color.DarkGray,
                modifier = Modifier.size(50.dp),
            )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var logger = "Greeting"
    Log.i(logger, "(re)composing")
    var usename = remember { mutableStateOf(name) }
    Text(
        text = "Hello ${usename.value}!",
        modifier = modifier.clickable {
            usename.value += (" " + usename.value)
            Log.i(logger, "username is now: ${usename.value}")
        },
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MADDemoTheme {
        Greeting("MAD")
    }
}
