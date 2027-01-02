package org.dieschnittstelle.mobile.android.kotlin.skeleton.view

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.ActionDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.AppScaffold
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.CreateEditDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.MediaItemListView
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.ProgressDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Die Übersicht zeigt je nach Zustand im ViewModel den passenden Dialog. [Kommentar KI-generiert]
// [BAS1.3] Öffne über das Plus den Dialog zum Erstellen eines Eintrags.
@Composable
fun MediaOverview(
    viewModel: MediaItemSharedViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaOverview"
    Log.i(logger, "recomposing")

    // LaunchedEffect startet den Ladevorgang beim Eintritt in die Übersicht. [Kommentar KI-generiert]
    // [BAS1.3] Lies die Einträge aus der lokalen Datenbank und zeige sie in der Liste an.
    LaunchedEffect(viewModel) {
        Thread {
            // Thread.sleep(3000)
            viewModel.readAllItems()
        }.start()
    }

    AppScaffold(
        title = "Medien",
        modifier = modifier,
        actions = {
            IconButton(
                onClick = {
                    viewModel.selectedItemForEdit.value =
                        generateRandomItem()

                    viewModel.showEditDialog.value = true
                },
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add new item",
                    modifier = Modifier.size(Sizes.icon),
                )
            }
        },
    ) { innerPadding ->
        MediaItemListView(
            viewModel,
            navController,
            modifier = Modifier.padding(innerPadding),
        )

        if (viewModel.showActionDialog.value) {
            ActionDialog(viewModel)
        }

        if (viewModel.showEditDialog.value) {
            CreateEditDialog(viewModel)
        }

        if (viewModel.showProgressDialog.value) {
            ProgressDialog(viewModel.showProgressDialog)
        }
    }
}
