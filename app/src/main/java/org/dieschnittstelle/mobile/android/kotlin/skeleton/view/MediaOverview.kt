package org.dieschnittstelle.mobile.android.kotlin.skeleton.view

import android.R.attr.title
import android.util.Log
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.ActionDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.EditDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.MediaItemListView
import org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components.ProgressDialog
import org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel.MediaItemSharedViewModel

// Die Übersicht zeigt je nach Zustand im ViewModel den passenden Dialog. [Kommentar KI-generiert]
// [BAS1.3] Öffne über das Plus den Dialog zum Erstellen eines Eintrags.
@OptIn(ExperimentalMaterial3Api::class)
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

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        // Kopfzeile
        topBar = {
            TopAppBar(
                title = {
                    Text("Medien")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            // später kommt hier eine Seitennavigation
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            modifier = Modifier.size(50.dp),
                        )
                    }
                },
                // Inhalt des FloatingActionButton aus der Demo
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
                            modifier = Modifier.size(50.dp),
                        )
                    }
                },
            )
        },

        // Hauptbereich
        content = { innerPadding ->

            MediaItemListView(
                viewModel,
                navController,
                modifier = Modifier.padding(innerPadding),
            )

            if (viewModel.showActionDialog.value) {
                ActionDialog(viewModel)
            }

            if (viewModel.showEditDialog.value) {
                EditDialog(viewModel)
            }

            if (viewModel.showProgressDialog.value) {
                ProgressDialog(viewModel.showProgressDialog)
            }
        },

        // Footer
        bottomBar = {
            Text(
                "Mobile Application Development – Semesterprojekt WS 2026/2027",
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(20.dp),
            )
        },

        )
}
