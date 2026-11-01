package org.dieschnittstelle.mobile.android.kotlin.skeleton

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.MADDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MADDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MediaListItemView(modifier = Modifier.padding(innerPadding))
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

// Datenmodell mit Titel, Bildquelle, Erstellungsdatum (1)
class MediaItem(var title : String, var src : String){
    var added = System.currentTimeMillis()
}

@Composable
fun MediaListItemView(modifier: Modifier = Modifier) {
    var myItem = MediaItem("lorem", "https://picsum.photos/200/300")
    Row(modifier = modifier){
        AsyncImage(model = myItem.src, contentDescription = myItem.title)
        Text(text = myItem.title, modifier=modifier)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var logger = "Greeting"
    Log.i(logger, "(re)composing")
    var usename = remember { mutableStateOf(name) }
    Text(
        text = "Hello ${usename.value}!",
        modifier = modifier.clickable{
            usename.value += (" " + usename.value)
            Log.i(logger, "username is now: ${usename.value}")
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MADDemoTheme {
        Greeting("MAD")
    }
}