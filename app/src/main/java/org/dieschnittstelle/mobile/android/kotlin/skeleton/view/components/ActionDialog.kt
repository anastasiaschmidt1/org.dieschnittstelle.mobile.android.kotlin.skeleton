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
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionDialog(
    showDialog: MutableState<Boolean>,
    selectedItemForEdit: MutableState<MediaItem>,
    showEditDialog: MutableState<Boolean>,
    crudOperations: MediaItemCRUDOperations,
) {

    val logger = "ActionDialog"

    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            showDialog.value = false
        },
    ) {
        Column {
            Text(
                text = selectedItemForEdit.value.title,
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
                        showEditDialog.value = true
                        showDialog.value = false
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
                        Thread {
                            crudOperations.deleteItem(selectedItemForEdit.value)
                        }.start()
                        showDialog.value = false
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
