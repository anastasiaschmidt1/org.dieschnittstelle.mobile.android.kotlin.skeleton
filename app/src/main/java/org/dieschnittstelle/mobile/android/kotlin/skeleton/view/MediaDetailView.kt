package org.dieschnittstelle.mobile.android.kotlin.skeleton.view

import android.content.Context
import android.provider.OpenableColumns
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel
import java.io.File
import java.io.FileOutputStream

// Die Leseansicht sucht den Eintrag anhand der übergebenen itemId. [Kommentar KI-generiert]
// [BAS4.1] Zeige den Titel des ausgewählten Eintrags in der Kopfzeile.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediaDetailview(
    itemId: Long,
    viewModel: MediaItemSharedViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaDetailView"

    Log.i(logger, "recomposing for id: $itemId")

    val mediaItem = remember {
        if (itemId == -1L) generateRandomItem() else viewModel.mediaItemStateList.find { current ->
            current.id == itemId
        }
    }

    if (mediaItem == null) {
        Text("MediaItem not found")
        return
    }

    val imgSrc = remember {
        mutableStateOf(mediaItem.src)
    }

    val currentContext = LocalContext.current

    // Die Bildauswahl ändert zunächst nur die vorläufige Bildquelle imgSrc. [Kommentar KI-generiert]
    // [FRM1.1–2] Ergänze im Editierdialog eine Bildauswahl mit Vorschau.
    val pickImage = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        Log.i(logger, "got uri: $uri")
        imgSrc.value = uri.toString()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(mediaItem.title)
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu",
                        modifier = Modifier.size(Sizes.icon),
                    )
                },
                actions = {
                    if (imgSrc.value != mediaItem.src) {
                        IconButton(
                            onClick = {
                                mediaItem.src = useSelectedImage(imgSrc, currentContext)
                                Thread {
                                    viewModel.updateItem(mediaItem)
                                }.start()
                                navController.popBackStack()
                            },
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Save Item",
                                modifier = Modifier.size(Sizes.icon),
                            )
                        }
                    }
                    IconButton(
                        onClick = {
                            pickImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Select Image",
                            modifier = Modifier.size(Sizes.icon),
                        )
                    }
                    IconButton(
                        onClick = {
                            Thread {
                                viewModel.deleteItem(mediaItem)
                            }.start()

                            navController.popBackStack()
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            modifier = Modifier.size(Sizes.icon),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
        ) {
            AsyncImage(
                // model = mediaItem!!.src,
                model = imgSrc.value,
                contentDescription = mediaItem.title,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth,
            )
        }
    }
}

// useSelectedImage kopiert das Bild in den App-Speicher und liefert die Datei-URI. [Kommentar KI-generiert]
// [FRM1.8] Mache das Bild beim Speichern des Eintrags dauerhaft lokal verfügbar.
fun useSelectedImage(imgSrc: MutableState<String>, context: Context): String {

    val logger = "MediaDetailView"

    // context.contentResolver.takePersistableUriPermission(imgSrc.value.toUri(), Intent.FLAG_GRANT_READ_URI_PERMISSION)

    val cursor = context.contentResolver.query(imgSrc.value.toUri(), null, null, null, null)
    cursor?.use {
        if (it.moveToFirst()) {
            val origfilename = it.getString(it.getColumnIndexOrThrow(OpenableColumns.DISPLAY_NAME))
            val size = it.getLong(it.getColumnIndexOrThrow(OpenableColumns.SIZE))
            Log.i(logger, "git file $origfilename of size $size")

            // Originalbilddatenlieferant
            val inputStream = context.contentResolver.openInputStream(
                imgSrc.value.toUri(),
            )

            val outputFilename = "${origfilename}.png"

            val file = File(context.filesDir, outputFilename)

            // Zieldatenempfänger
            val outputStream = FileOutputStream(file)

            inputStream?.copyTo(outputStream)

            inputStream?.close()
            outputStream.close()

            return "file://$file"
        }
    }

    return "https://picsum.photos/500/10"
}
