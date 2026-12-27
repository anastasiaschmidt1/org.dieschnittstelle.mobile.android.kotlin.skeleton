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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.ActionDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.EditDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.MediaItemListView

@Composable
fun MediaOverview(
    crudOperations: MediaItemCRUDOperations,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {

    val logger = "MediaOverview"
    Log.i(logger, "recomposing")

    val showActionDialog = mutableStateOf(false)

    val showEditDialog = mutableStateOf(false)

    val selectedItemForEdit = mutableStateOf(generateRandomItem())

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
                        showEditDialog.value = true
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
        Log.i(logger + " Scaffold", "recomposition")
        MediaItemListView(
            showActionDialog,
            selectedItemForEdit,
            crudOperations,
            navController,
            modifier = Modifier.padding(innerPadding),
        )
        if (showActionDialog.value) {
            ActionDialog(showActionDialog, selectedItemForEdit, showEditDialog, crudOperations)
        }

        if (showEditDialog.value) {
            EditDialog(showEditDialog, selectedItemForEdit, crudOperations)
        }

    }
}
