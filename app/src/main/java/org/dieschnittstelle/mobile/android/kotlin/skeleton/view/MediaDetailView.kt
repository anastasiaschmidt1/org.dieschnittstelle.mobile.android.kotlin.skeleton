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
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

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

    val mediaItem = viewModel.mediaItemStateList.find { current ->
        current.id == itemId
    }

    if (mediaItem == null) {
        Text("MediaItem not found")
        return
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
                        modifier = Modifier.size(50.dp)
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            Thread {
                                viewModel.deleteItem(mediaItem)
                            }.start()

                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = mediaItem.src,
                contentDescription = mediaItem.title,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
        }
    }
}
