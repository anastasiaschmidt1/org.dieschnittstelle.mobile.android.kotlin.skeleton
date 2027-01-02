package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.window.DialogProperties
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppColors
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppShapes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppTypography
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Das Menü verwendet selectedItemForEdit und löscht derzeit ohne Rückfrage. [Kommentar KI-generiert]
// [BAS2.1] Zeige den Titel des Eintrags und die Aktionen „Löschen“ und „Editieren“ an.
// [FRM3.4–5] Frage in Listen- und Leseansicht vor dem Löschen nach einer Bestätigung.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionDialog(
    viewModel: MediaItemSharedViewModel,
) {
    val titleBarColor = AppColors.surfaceVariant
    val titleBarContentColor = AppColors.onSurfaceVariant

    // Action-Dialog analog zu Create/Edit-Dialog als Card umsetzen
    BasicAlertDialog(
        onDismissRequest = {
            viewModel.showActionDialog.value = false
        },
        properties = DialogProperties(),
    ) {
        Card(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = AppShapes.large,
            colors = CardDefaults.cardColors(
                containerColor = AppColors.surface,
            ),
        )
        {
            Column {

                TopAppBar(
                    title = {
                        Text(
                            text = viewModel.selectedItemForEdit.value.title,
                            style = AppTypography.titleLarge,
                            maxLines = 2, // TODO: am besten bei Erstellung die max. Länge vorgeben
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = titleBarColor,
                        titleContentColor = titleBarContentColor,
                        navigationIconContentColor = titleBarContentColor,
                        actionIconContentColor = titleBarContentColor,
                    ),
                    actions = {
                        IconButton(
                            onClick = {
                                viewModel.showActionDialog.value = false
                            },
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                modifier = Modifier.size(Sizes.icon),
                            )
                        }
                    },
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.showEditDialog.value = true
                            viewModel.showActionDialog.value = false
                        },
                ) {
                    Icon(
                        imageVector = Icons.Default.Create,
                        contentDescription = "Edit",
                        modifier = Modifier.size(Sizes.icon),
                    )
                    Text(
                        text = "Edit",
                        style = AppTypography.bodyLarge,
                        modifier = Modifier.padding(Spacing.sm),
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
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        modifier = Modifier.size(Sizes.icon),
                    )
                    Text(
                        text = "Delete",
                        style = AppTypography.bodyLarge,
                        modifier = Modifier.padding(Spacing.sm),
                    )
                }
            }
        }
    }
}
