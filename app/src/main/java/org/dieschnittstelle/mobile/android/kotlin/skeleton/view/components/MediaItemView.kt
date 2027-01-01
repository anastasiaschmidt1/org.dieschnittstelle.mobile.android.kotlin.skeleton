package org.dieschnittstelle.mobile.android.kotlin.skeleton.view.components

import android.util.Log
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MediaItemView(
    myItemObj: MediaItem,
    updated: MutableState<Boolean>,
    onSelect: (MediaItem) -> Unit,
    onSelectOptions: (MediaItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val logger = "MediaItemView"

    Log.i(logger, "recomposing for: ${myItemObj}")
    updated.value = false


    Row(
        modifier = modifier
            .padding(0.dp, 5.dp, 0.dp, 5.dp)
            .clickable(
                onClick =
                    {
                        Log.i(logger, "onSelect will be run")
                        onSelect.invoke(myItemObj)
                    },
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = myItemObj.src,
            contentDescription = myItemObj.title,
            modifier = Modifier
                .width(100.dp)
                .height(100.dp),
            contentScale = ContentScale.Crop, // Anpassung ggü. der Demo damit die Bilder nicht verzerrt werden
            //contentScale = ContentScale.FillBounds,
        )
        Spacer(Modifier.width(20.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = myItemObj.title,
                fontSize = 30.sp,
                maxLines = 1,
                // Laufschrift zum ausprobieren:
                // modifier = Modifier.basicMarquee(),
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = SimpleDateFormat("dd.MMMM.yyyy HH:mm", Locale.GERMANY)
                    .format(Date(myItemObj.added)),
                fontSize = 15.sp,
            ) // Datum in eine lesbare Form überführen (Umsetzung mit Ai)
            Text(
                text = updated.value.toString(),
                fontSize = 15.sp,
                modifier = Modifier.height(0.dp),
            )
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
                tint = Color.DarkGray,
                modifier = Modifier.size(50.dp),
            )
        }
    }
}
