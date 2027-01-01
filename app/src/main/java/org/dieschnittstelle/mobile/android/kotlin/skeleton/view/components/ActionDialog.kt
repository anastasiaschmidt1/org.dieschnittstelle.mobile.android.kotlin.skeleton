package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Das Menü verwendet selectedItemForEdit und löscht derzeit ohne Rückfrage. [Kommentar KI-generiert]
// [BAS2.1] Zeige den Titel des Eintrags und die Aktionen „Löschen“ und „Editieren“ an.
// [FRM3.4–5] Frage in Listen- und Leseansicht vor dem Löschen nach einer Bestätigung.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionDialog(
    viewModel: MediaItemSharedViewModel,
) {

    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            viewModel.showActionDialog.value = false
        },
    ) {
        Column {

            Text(
                text = viewModel.selectedItemForEdit.value.title,
                fontSize = 35.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(12.dp),
            )

            HorizontalDivider()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        viewModel.showEditDialog.value = true
                        viewModel.showActionDialog.value = false
                    },
            ) {
                Text(
                    text = "Edit",
                    fontSize = 35.sp,
                    modifier = Modifier.padding(12.dp),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val item = viewModel.selectedItemForEdit.value

                        Thread {
                            viewModel.deleteItem(item)
                        }.start()

                        viewModel.showActionDialog.value = false
                    },
            ) {
                Text(
                    text = "Delete",
                    fontSize = 35.sp,
                    modifier = Modifier.padding(12.dp),
                )
            }
        }
    }
}
