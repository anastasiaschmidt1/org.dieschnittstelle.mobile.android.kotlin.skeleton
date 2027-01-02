package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Das Menü verwendet selectedItemForEdit und löscht derzeit ohne Rückfrage. [Kommentar KI-generiert]
// [BAS2.1] Zeige den Titel des Eintrags und die Aktionen „Löschen“ und „Editieren“ an.
// [FRM3.4–5] Frage in Listen- und Leseansicht vor dem Löschen nach einer Bestätigung.
@Composable
fun ActionDialog(
    viewModel: MediaItemSharedViewModel,
) {
    AppDialog(
        title = viewModel.selectedItemForEdit.value.title,
        onDismiss = { viewModel.showActionDialog.value = false },
    ) {
        DialogAction(text = "Edit", icon = Icons.Default.Create) {
            viewModel.showEditDialog.value = true
            viewModel.showActionDialog.value = false
        }

        DialogAction(text = "Delete", icon = Icons.Default.Delete) {
            val item = viewModel.selectedItemForEdit.value

            Thread {
                viewModel.deleteItem(item)
            }.start()

            viewModel.showActionDialog.value = false
        }
    }
}
