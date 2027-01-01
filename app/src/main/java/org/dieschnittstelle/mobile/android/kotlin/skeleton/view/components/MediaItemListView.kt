package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Die LazyColumn erstellt die Listenzeilen bei Bedarf. [Kommentar KI-generiert]
// [BAS1.2] Zeige pro Zeile Bild, Titel, Erstellungsdatum und das Optionssymbol.
@Composable
fun MediaItemListView(
    viewModel: MediaItemSharedViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaItemListView"

    Log.i(
        logger,
        "recomposing for list with ${viewModel.mediaItemStateList.size} items",
    )

    LazyColumn(modifier = modifier) {

        itemsIndexed(viewModel.mediaItemStateList) { index, item ->

            val updatedState = remember { mutableStateOf(false) }

            MediaItemView(
                item,
                updatedState,
                onSelect = { item ->
                    navController.navigate("detailview/${item.id}")
                },
                onSelectOptions = { item ->
                    viewModel.selectedItemForEdit.value = item
                    viewModel.showActionDialog.value = true
                },
            )

            if (index < viewModel.mediaItemStateList.lastIndex) {
                HorizontalDivider()
            }
        }
    }
}
