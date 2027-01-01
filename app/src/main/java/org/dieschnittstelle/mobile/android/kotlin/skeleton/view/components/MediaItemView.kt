package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppColors
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.AppTypography
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Sizes
import org.dieschnittstelle.mobile.android.kotlin.skeleton.ui.theme.Spacing
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MediaItemView(
    myItemObj: MediaItem,
    onSelect: (MediaItem) -> Unit,
    onSelectOptions: (MediaItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaItemView"

    Log.i(logger, "recomposing for: ${myItemObj}")

    Row(
        modifier = modifier
            .clickable(
                onClick =
                    {
                        Log.i(logger, "onSelect will be run")
                        onSelect.invoke(myItemObj)
                    },
            )
            .padding(
                start = Spacing.sm,
                end = Spacing.xxs,
                top = Spacing.xs,
                bottom = Spacing.xs,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = myItemObj.src,
            contentDescription = myItemObj.title,
            modifier = Modifier.size(Sizes.thumbnail),
            contentScale = ContentScale.Crop, // Anpassung ggü. der Demo damit die Bilder nicht verzerrt werden
            //contentScale = ContentScale.FillBounds,
        )
        Spacer(Modifier.width(Spacing.sm))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(Spacing.xxs),
        ) {
            Text(
                text = myItemObj.title,
                style = AppTypography.titleMedium,
                maxLines = 1,
                // Laufschrift zum ausprobieren:
                // modifier = Modifier.basicMarquee(),
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = SimpleDateFormat("dd.MMMM.yyyy HH:mm", Locale.GERMANY)
                    .format(Date(myItemObj.added)),
                style = AppTypography.bodyMedium,
            ) // Datum in eine lesbare Form überführen (Umsetzung mit AI)
        }
        IconButton(
            onClick = {
                Log.i(logger, "onSelectOptions will be run")
                onSelectOptions.invoke(myItemObj)
            },
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Options",
                tint = AppColors.onSurfaceVariant,
                modifier = Modifier.size(Sizes.icon),
            )
        }
    }
}
