package org.dieschnittstelle.mobile.android.kotlin.skeleton.view

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.room.util.TableInfo
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediaDetailview(
    itemId: Long,
    crudOperations: MediaItemCRUDOperations,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {

    val logger = "MediaDetailView"
    Log.i(logger, "recomposing for id: $itemId")

    val mediaItem = remember {
        crudOperations.getAllItems().find { current ->
            current.id == itemId
        }
    }

    Log.i(logger, "recomposing mediaItem: $mediaItem")


    Scaffold(
        topBar = {
            TopAppBar(
                {
                    Text(mediaItem!!.title)
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu",
                        modifier = Modifier.size(50.dp),
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            Thread {
                                crudOperations.deleteItem(mediaItem!!)
                            }.start()
                            navController.popBackStack()
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            modifier = Modifier.size(30.dp),
                        )
                    }
                },
                modifier = Modifier,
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
                mediaItem!!.src,
                mediaItem.title,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth(),
                contentScale = ContentScale.FillWidth,
            )
        }
    }

}
