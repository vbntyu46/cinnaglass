package com.sosauce.cinnamon.core.ui.components.menus

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.util.fastForEach
import com.sosauce.cinnamon.core.ui.miuix.MiuixDropdownPopup
import com.sosauce.cinnamon.core.ui.miuix.MiuixMenuItem
import com.sosauce.cinnamon.features.messaging.presentation.conversation.components.bottombar.MoreOptions

/**
 * HyperOS popup menu listing [options], it is dismissed once an option is clicked
 */
@Composable
fun MoreOptionsMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    options: List<MoreOptions>
) {
    MiuixDropdownPopup(
        expanded = expanded,
        onDismissRequest = onDismissRequest
    ) {
        options.fastForEach { option ->
            MiuixMenuItem(
                text = stringResource(option.text),
                icon = option.icon,
                tint = option.tint,
                onClick = {
                    option.onClick()
                    onDismissRequest()
                }
            )
        }
    }
}
