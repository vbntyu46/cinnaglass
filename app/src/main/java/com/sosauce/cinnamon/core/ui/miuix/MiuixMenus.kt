package com.sosauce.cinnamon.core.ui.miuix

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.sosauce.cinnamon.R
import com.sosauce.cinnamon.core.ui.style.isMaterial
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.DropdownDefaults
import top.yukonga.miuix.kmp.basic.DropdownImpl
import top.yukonga.miuix.kmp.basic.DropdownItem
import top.yukonga.miuix.kmp.basic.ListPopupColumn
import top.yukonga.miuix.kmp.basic.PopupPositionProvider
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.window.WindowListPopup

/**
 * HyperOS popup menu (Miuix [WindowListPopup] + [ListPopupColumn]).
 * Must be placed next to its anchor (typically in the same Box as the button opening it).
 */
@Composable
fun MiuixDropdownPopup(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    alignEnd: Boolean = true,
    content: @Composable () -> Unit
) {
    if (isMaterial()) {
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest
        ) {
            content()
        }
        return
    }
    WindowListPopup(
        show = expanded,
        alignment = if (alignEnd) PopupPositionProvider.Align.End else PopupPositionProvider.Align.Start,
        onDismissRequest = onDismissRequest
    ) {
        ListPopupColumn {
            Spacer(Modifier.height(8.dp))
            content()
            Spacer(Modifier.height(8.dp))
        }
    }
}

/** A row of a [MiuixDropdownPopup], rendered by Miuix [DropdownImpl]. */
@Composable
fun MiuixMenuItem(
    text: String,
    onClick: () -> Unit,
    selected: Boolean = false,
    @DrawableRes icon: Int? = null,
    summary: String? = null,
    enabled: Boolean = true,
    tint: Color? = null
) {
    if (isMaterial()) {
        val color = when {
            selected -> MaterialTheme.colorScheme.primary
            tint != null -> tint
            else -> MaterialTheme.colorScheme.onSurface
        }
        val leading: (@Composable () -> Unit)? = if (icon != null) {
            { Icon(painter = painterResource(icon), contentDescription = null, tint = color) }
        } else null
        val trailing: (@Composable () -> Unit)? = when {
            selected -> {
                { Icon(painter = painterResource(R.drawable.check), contentDescription = null, tint = color) }
            }

            summary != null -> {
                { Text(text = summary, style = MaterialTheme.typography.labelMedium) }
            }

            else -> null
        }
        DropdownMenuItem(
            text = { Text(text = text, color = color) },
            onClick = onClick,
            enabled = enabled,
            leadingIcon = leading,
            trailingIcon = trailing
        )
        return
    }
    val colors = MiuixTheme.colorScheme
    val contentColor = tint ?: colors.onSurfaceContainer
    val item = DropdownItem(
        text = text,
        enabled = enabled,
        summary = summary,
        icon = icon?.let { res ->
            @Composable { modifier: Modifier ->
                Icon(
                    painter = painterResource(res),
                    contentDescription = null,
                    tint = if (selected) colors.primary else contentColor,
                    modifier = modifier.size(22.dp)
                )
            }
        }
    )
    DropdownImpl(
        item = item,
        optionSize = 3,
        isSelected = selected,
        index = 1,
        dropdownColors = DropdownDefaults.dropdownColors(contentColor = contentColor),
        enabled = enabled,
        isFirst = false,
        isLast = false,
        onSelectedIndexChange = { onClick() }
    )
}
