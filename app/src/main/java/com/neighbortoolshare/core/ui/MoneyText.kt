package com.neighbortoolshare.core.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.money.MoneyFormatter
import java.util.Locale

@Composable
fun MoneyText(
    money: Money,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.onSurface,
) {
    val locale = LocalConfiguration.current.locales[0] ?: Locale.getDefault()
    val formatted = remember(money, locale) {
        MoneyFormatter.format(money, locale)
    }
    Text(
        text = formatted,
        modifier = modifier,
        style = style,
        color = color,
    )
}
