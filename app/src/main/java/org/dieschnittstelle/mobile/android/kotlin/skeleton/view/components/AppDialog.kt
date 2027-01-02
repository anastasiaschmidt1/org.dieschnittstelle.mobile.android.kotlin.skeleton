package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppColors
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppShapes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppTypography
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing

// Titelleiste und Schließen-Button sind gemeinsam, der Inhalt kommt vom Aufrufer. [Kommentar KI-generiert]
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDialog(
    title: String,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit,
) {
    BasicAlertDialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = AppShapes.large,
            colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        ) {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        style = AppTypography.titleLarge,
                        maxLines = 2, // TODO: am besten bei Erstellung die max. Länge vorgeben
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppColors.surfaceVariant,
                    titleContentColor = AppColors.onSurfaceVariant,
                    actionIconContentColor = AppColors.onSurfaceVariant,
                ),
                actions = {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            modifier = Modifier.size(Sizes.icon),
                        )
                    }
                },
            )
            content()
        }
    }
}

@Composable
fun DialogAction(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(Spacing.sm),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(Sizes.icon),
        )
        Spacer(Modifier.width(Spacing.sm))
        Text(
            text = text,
            style = AppTypography.bodyLarge,
            modifier = Modifier.weight(1f),
        )
    }
}
