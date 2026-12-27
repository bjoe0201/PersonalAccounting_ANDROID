package com.finance.manager.android.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.manager.android.ui.theme.extendedColors
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor

// ─── Category Badge ──────────────────────────────────────────

data class CategoryMeta(
    val emoji: String,
    val bgColor: Color,
    val lightColor: Color,
)

private val CATEGORY_ICONS = mapOf(
    "飲食" to CategoryMeta("🍔", Color(0xFFFF8F00), Color(0xFFFFF3E0)),
    "交通" to CategoryMeta("🚇", Color(0xFF1565C0), Color(0xFFE3F2FD)),
    "住屋" to CategoryMeta("🏠", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
    "娛樂" to CategoryMeta("🎮", Color(0xFF6A1B9A), Color(0xFFF3E5F5)),
    "醫療" to CategoryMeta("💊", Color(0xFFC62828), Color(0xFFFFEBEE)),
    "購物" to CategoryMeta("🛍", Color(0xFFE65100), Color(0xFFFBE9E7)),
    "薪資" to CategoryMeta("💰", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
    "投資" to CategoryMeta("📈", Color(0xFF004D40), Color(0xFFE0F2F1)),
    "轉帳" to CategoryMeta("🔄", Color(0xFF1565C0), Color(0xFFE3F2FD)),
    "其他" to CategoryMeta("📋", Color(0xFF546E7A), Color(0xFFECEFF1)),
)

private val DEFAULT_CATEGORY_META = CategoryMeta("📋", Color(0xFF546E7A), Color(0xFFECEFF1))

fun getCategoryMeta(categoryName: String?): CategoryMeta {
    if (categoryName == null) return DEFAULT_CATEGORY_META
    return CATEGORY_ICONS[categoryName] ?: DEFAULT_CATEGORY_META
}

@Composable
fun CategoryBadge(
    categoryName: String?,
    size: Dp = 38.dp,
    modifier: Modifier = Modifier,
) {
    val meta = getCategoryMeta(categoryName)
    Box(
        modifier = modifier
            .size(size)
            .background(meta.lightColor, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = meta.emoji,
            fontSize = (size.value * 0.48f).sp,
        )
    }
}

// ─── Amount Text ─────────────────────────────────────────────

fun formatAmount(amount: Double): String {
    val abs = abs(amount)
    return if (abs == floor(abs) && !abs.isInfinite()) {
        String.format(Locale.getDefault(), "%,.0f", abs)
    } else {
        String.format(Locale.getDefault(), "%,.2f", abs)
    }
}

@Composable
fun AmountText(
    amount: Double,
    isTransfer: Boolean = false,
    showSign: Boolean = true,
    fontSize: TextUnit = 14.sp,
    modifier: Modifier = Modifier,
) {
    val ec = MaterialTheme.extendedColors
    val color = when {
        isTransfer -> ec.transferBlue
        amount > 0 -> ec.incomeGreen
        amount < 0 -> ec.expenseRed
        else -> MaterialTheme.colorScheme.onSurface
    }
    val sign = if (showSign) {
        when {
            amount > 0 -> "+"
            amount < 0 -> "-"
            else -> ""
        }
    } else ""

    Text(
        text = "${sign}T\$${formatAmount(amount)}",
        color = color,
        fontWeight = FontWeight.SemiBold,
        fontSize = fontSize,
        modifier = modifier,
    )
}

// ─── Section Header ──────────────────────────────────────────

@Composable
fun SectionHeader(
    title: String,
    action: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.extendedColors.onSurfaceVariant,
            letterSpacing = 1.sp,
        )
        if (action != null && onAction != null) {
            Text(
                text = action,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(start = 8.dp),
            )
        }
    }
}

// ─── Chip ────────────────────────────────────────────────────

@Composable
fun FinanceChip(
    label: String,
    color: Color = MaterialTheme.colorScheme.primary,
    backgroundColor: Color = color.copy(alpha = 0.1f),
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(backgroundColor, RoundedCornerShape(100.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Medium,
        )
    }
}

// ─── Divider ─────────────────────────────────────────────────

@Composable
fun FinanceDivider(
    horizontalPadding: Dp = 0.dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding)
            .height(1.dp)
            .background(MaterialTheme.extendedColors.outlineVariant.copy(alpha = 0.6f)),
    )
}
