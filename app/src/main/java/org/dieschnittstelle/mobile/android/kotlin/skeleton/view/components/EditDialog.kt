package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Bei ID 0 ruft der Dialog createItem auf, sonst updateItem. [Kommentar KI-generiert]
// [BAS3.8] Erstelle oder ändere den Eintrag und aktualisiere die Liste.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditDialog(
    viewModel: MediaItemSharedViewModel,
    modifier: Modifier = Modifier,
) {
    val logger = "EditDialog"
    val selectedItem = viewModel.selectedItemForEdit.value

    // rememberSaveable erhält den Titelentwurf beim Drehen des Geräts. [Kommentar KI-generiert]
    // [ORI1.3] Erhalte beim Drehen den Zustand des Editierdialogs einschließlich der Bildvorschau.
    val titleFieldInput = rememberSaveable(selectedItem.id) {
        mutableStateOf(selectedItem.title)
    }

    val focusRequester = remember { FocusRequester() }

    BasicAlertDialog(
        onDismissRequest = {
            viewModel.showEditDialog.value = false
        },
        properties = DialogProperties(),
    ) {
        Card(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
        ) {
            Text(
                "Create/Edit",
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth(),
            )

            HorizontalDivider()

            TextField(
                modifier = Modifier
                    .padding(12.dp)
                    .focusRequester(focusRequester),
                value = titleFieldInput.value,
                onValueChange = { newValue ->
                    Log.i(logger, "onValueChange(): $newValue")
                    titleFieldInput.value = newValue
                },
            )

            Row {
                TextButton(
                    modifier = Modifier.padding(12.dp),
                    onClick = {
                        viewModel.showEditDialog.value = false
                    },
                ) {
                    Text("Cancel", fontSize = 16.sp)
                }

                TextButton(
                    modifier = Modifier.padding(12.dp),
                    onClick = {
                        val item = MediaItem(
                            titleFieldInput.value,
                            selectedItem.src,
                        )

                        item.id = selectedItem.id
                        item.added = selectedItem.added

                        Thread {
                            if (item.id == 0L) {
                                viewModel.createItem(item)
                            } else {
                                viewModel.updateItem(item)
                            }
                        }.start()

                        viewModel.showEditDialog.value = false
                    },
                ) {
                    Text("Save", fontSize = 16.sp)
                }
            }
        }
    }
}
