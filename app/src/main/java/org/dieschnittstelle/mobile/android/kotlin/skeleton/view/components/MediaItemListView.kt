package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations


@Composable
fun MediaItemListView(
    actionDialogShown: MutableState<Boolean>,
    selectedItemForEdit: MutableState<MediaItem>,
    crudOperations: MediaItemCRUDOperations,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaItemListView"

    Log.i(logger, "recomposing for list with ${crudOperations.getAllItems().size} items")
    LazyColumn(modifier = modifier) {
        Log.i("LazyColumn", "recomposing for list with ${crudOperations.getAllItems().size} elements")
        itemsIndexed(crudOperations.getAllItems()) { index, item ->
            val updatedState = mutableStateOf(false)
            MediaItemView(
                item,
                updatedState,
                onSelect = { item ->
                    navController.navigate("detailview/${item.id}")

                    /*
                    item.title += (" " + item.title)
                    Thread {
                        crudOperations.updateItem(item)
                        updatedState.value = true
                    }.start()
                    */

                    Log.i(logger, "modified myItem to: $item")
                },
                onSelectOptions = { item ->
                    /*
                    Log.i(logger, "will remove element from list: ${item}")
                    Thread {
                        crudOperations.deleteItem(item)
                    }.start()
                     */
                    selectedItemForEdit.value = item
                    actionDialogShown.value = true
                },
            )
            if (index < crudOperations.getAllItems().lastIndex) {
                HorizontalDivider()
            }
        }
    }
}

