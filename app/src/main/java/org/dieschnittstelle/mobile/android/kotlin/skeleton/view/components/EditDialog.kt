package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
            TextField(
                value = titleFieldInput.value,
                onValueChange = { newValue ->
                    Log.i(logger, "onValueVhange(): newValue: $newValue")
                    titleFieldInput.value = newValue
                },
            )
        }
    }
}
