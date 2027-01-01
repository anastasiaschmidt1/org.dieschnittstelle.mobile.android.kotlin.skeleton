package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppColors
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppShapes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes

// readAllItems blendet den Ladekreis im finally-Block wieder aus. [Kommentar KI-generiert]
// [BAS1.3] Zeige die geladenen Einträge in der Übersicht an.
@Composable
fun ProgressDialog(
    showDialog: MutableState<Boolean>,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = {
            showDialog.value = false
        },
        DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
        ),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .size(Sizes.progressDialog)
                .background(AppColors.surface, shape = AppShapes.large),
        ) {
            CircularProgressIndicator()
        }
    }
}
