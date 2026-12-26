package org.dieschnittstelle.mobile.android.kotlin.skeleton.view

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.MediaItemListView

@Composable
fun MediaOverview(
    crudOperations: MediaItemCRUDOperations,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {

    Thread {
        crudOperations.readAllItems()
    }.start()

    Log.i("MediaOverview", "read items: ${crudOperations.getAllItems()}")

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                {
                    val newItem = generateRandomItem()
                    Log.i("FloatingActionButton", "adding new element to the list $newItem")

                    Thread {
                        crudOperations.createItem(newItem)
                    }.start()
                },
            )
            {
                Icon(
                    imageVector = Icons.Default.Add,
                    "Add new item",
                    modifier = Modifier.size(50.dp),
                )
            }
        },

        ) { innerPadding ->
        MediaItemListView(crudOperations, navController, modifier = Modifier.padding(innerPadding))
    }
}
