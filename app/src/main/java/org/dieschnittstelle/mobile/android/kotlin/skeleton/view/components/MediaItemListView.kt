package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Die LazyColumn erstellt die Listenzeilen bei Bedarf. [Kommentar KI-generiert]
// [BAS1.2] Zeige pro Zeile Bild, Titel, Erstellungsdatum und das Optionssymbol.
@Composable
fun MediaItemListView(
    viewModel: MediaItemSharedViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {

    val listState = rememberLazyListState()

    val logger = "MediaItemListView"

    Log.i(
        logger,
        "recomposing for list with ${viewModel.mediaItemStateList.size} items",
    )

    LazyColumn(
        modifier = modifier,
        state = listState,
        contentPadding = PaddingValues(vertical = Spacing.xs),
    ) {

        itemsIndexed(viewModel.mediaItemStateList) { index, item ->

            MediaItemView(
                item,
                modifier = Modifier.fadeOnScroll(listState, index),
                onSelect = { item ->
                    navController.navigate("detailview/${item.id}")
                },
                onSelectOptions = { item ->
                    viewModel.selectedItemForEdit.value = item
                    viewModel.showActionDialog.value = true
                },
            )

            // Divider entfernen, stattdessen sorgen Abstände für optische Trennung
            /*
            if (index < viewModel.mediaItemStateList.lastIndex) {
                HorizontalDivider()
            }
             */
        }
    }
}

// UI-Spielerei damit die Elemente, die nicht in View sind von transparent zu sichtbar wechseln
private fun Modifier.fadeOnScroll(
    listState: LazyListState,
    index: Int,
): Modifier = graphicsLayer {
    val layout = listState.layoutInfo
    val row = layout.visibleItemsInfo.find { it.index == index }

    if (row != null) {
        val top = maxOf(row.offset, layout.viewportStartOffset)
        val bottom = minOf(row.offset + row.size, layout.viewportEndOffset)

        val visibleHeight = bottom - top

        alpha = (visibleHeight.toFloat() / row.size).coerceIn(0f, 1f)
    }
}
