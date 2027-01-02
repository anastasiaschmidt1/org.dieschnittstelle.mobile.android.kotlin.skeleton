package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Übersicht der Dialoge und ihrer Aufrufwege [Kommentar KI-generiert]
// MediaOverview
// ├── Plus (+) → CreateEditDialog → Add (ID 0)
// └── Optionen (⋮) → ActionDialog
//     ├── Edit → CreateEditDialog → Edit (bestehende ID)
//     └── Delete → aktuell direkt löschen, ab FRM3 über einen Bestätigungsdialog

@Composable
fun CreateEditDialog(
    viewModel: MediaItemSharedViewModel,
    modifier: Modifier = Modifier,
) {

    val logger = "CreateEditDialog"
    val selectedItem = viewModel.selectedItemForEdit.value
    val focusRequester = remember { FocusRequester() }
    val initialTitle =
        if (selectedItem.id == 0L) "" else selectedItem.title // Entweder Placeholder-Titel wenn neues Element angelegt wird oder vorhandenen Titel
    val titleFieldInput = rememberSaveable(
        selectedItem.id,
        stateSaver = TextFieldValue.Saver,
    ) {
        mutableStateOf(
            TextFieldValue(
                text = initialTitle,
                selection = TextRange(initialTitle.length),
            ),
        )
    } // Damit der Cursor nach dem bereits vorhandenem Text gesetzt wird und nicht vorher

    // Es wird unterschieden, ob neues Element angelegt werden soll oder vorhandenes editiert wird
    if (selectedItem.id == 0L) {

        // Create
        AppDialog(
            title = "New Media",
            onDismiss = {
                viewModel.showEditDialog.value = false
            },
        ) {
            TextField(
                modifier = Modifier
                    .padding(Spacing.sm)
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = titleFieldInput.value,
                placeholder = {
                    Text("title")
                },
                onValueChange = { newValue ->
                    titleFieldInput.value = newValue
                },
            )
            LaunchedEffect(Unit) {
                focusRequester.requestFocus()
            }
            // "Abbrechen"-Button weglassen da "Close"-Button im Template vorhanden ist
            /*
            DialogAction(
                text = "Cancel",
                icon = Icons.Default.Clear,
            ) {
                viewModel.showEditDialog.value = false
            }
             */
            DialogAction(
                text = "Create",
                icon = Icons.Default.Check,
            ) {
                val item = MediaItem(
                    titleFieldInput.value.text,
                    selectedItem.src,
                )

                Thread {
                    viewModel.createItem(item)
                }.start()

                viewModel.showEditDialog.value = false
            }
        }
    } else {

        // Edit
        AppDialog(
            title = "Edit Media",
            onDismiss = {
                viewModel.showEditDialog.value = false
            },
        ) {
            TextField(
                modifier = Modifier
                    .padding(Spacing.sm)
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = titleFieldInput.value,
                onValueChange = { newValue ->
                    titleFieldInput.value = newValue
                },
            )
            LaunchedEffect(Unit) {
                focusRequester.requestFocus()
            }
            DialogAction(
                text = "Delete",
                icon = Icons.Default.Delete,
            ) {
                Thread {
                    viewModel.deleteItem(selectedItem)
                }.start()

                viewModel.showEditDialog.value = false
            }

            DialogAction(
                text = "Save",
                icon = Icons.Default.Check,
            ) {
                selectedItem.title = titleFieldInput.value.text

                Thread {
                    viewModel.updateItem(selectedItem)
                }.start()

                viewModel.showEditDialog.value = false
            }
        }
    }
}
