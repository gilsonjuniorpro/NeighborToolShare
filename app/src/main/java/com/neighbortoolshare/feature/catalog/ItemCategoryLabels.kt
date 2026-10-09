package com.neighbortoolshare.feature.catalog

import androidx.annotation.StringRes
import com.neighbortoolshare.R
import com.neighbortoolshare.core.catalog.domain.ItemCategory

@StringRes
fun ItemCategory.labelRes(): Int = when (this) {
    ItemCategory.DRILL -> R.string.category_drill
    ItemCategory.LADDER -> R.string.category_ladder
    ItemCategory.SEWING_MACHINE -> R.string.category_sewing_machine
    ItemCategory.SAW -> R.string.category_saw
    ItemCategory.VACUUM -> R.string.category_vacuum
    ItemCategory.GENERATOR -> R.string.category_generator
    ItemCategory.CAMPING -> R.string.category_camping
    ItemCategory.OTHER -> R.string.category_other
}
