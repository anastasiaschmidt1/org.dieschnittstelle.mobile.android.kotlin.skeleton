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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDOperations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditDialog(
    showDialog: MutableState<Boolean>,
    selectedItemForEdit: MutableState<MediaItem>,
    crudOperations: MediaItemCRUDOperations,
    modifier: Modifier = Modifier,
) {
    val logger = "EditDialog"
    var titleFieldInput = remember { mutableStateOf("") }

    var focusRequester = remember { FocusRequester() }

    BasicAlertDialog(
        onDismissRequest = {
            showDialog.value = false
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
                    Log.i(logger, "onValueVhange(): newValue: $newValue")
                    titleFieldInput.value = newValue
                },
            )
            Row {
                TextButton(
                    modifier = Modifier.padding(12.dp),
                    onClick = {

                    },
                ) {
                    Text("Cancel", fontSize = 16.sp)
                }
                TextButton(
                    modifier = Modifier.padding(12.dp),
                    onClick = {

                    },
                ) {
                    Text("Save", fontSize = 16.sp)
                }
            }
        }
    }
}
