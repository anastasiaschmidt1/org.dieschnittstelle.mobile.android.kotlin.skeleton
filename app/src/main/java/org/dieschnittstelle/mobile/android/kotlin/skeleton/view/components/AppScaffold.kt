package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppColors
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppTypography
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing

// Jede Ansicht liefert Titel, Aktionen und Hauptinhalt. [Kommentar KI-generiert]
// [BAS1.2] Gliedere die Übersicht in Kopfzeile, Hauptbereich und Fußzeile.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title: String,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    bottomActions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    val barColor = AppColors.surfaceVariant
    val barContentColor = AppColors.onSurfaceVariant

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        style = AppTypography.titleLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = barColor,
                    titleContentColor = barContentColor,
                    navigationIconContentColor = barContentColor,
                    actionIconContentColor = barContentColor,
                ),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            // später kommt hier eine Seitennavigation
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            modifier = Modifier.size(Sizes.icon),
                        )
                    }
                },
                actions = actions,
            )
        },
        // Footer
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(barColor)
                    .navigationBarsPadding()
                    .padding(horizontal = Spacing.xs, vertical = Spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                bottomActions()

                Text(
                    "MAD Semesterprojekt\nWS 2026/27",
                    style = AppTypography.bodyMedium,
                    color = barContentColor,
                    textAlign = TextAlign.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(barColor)
                        .navigationBarsPadding()
                        .padding(horizontal = Spacing.sm, vertical = Spacing.xs),
                )
            }
        },
        content = content,
    )
}
