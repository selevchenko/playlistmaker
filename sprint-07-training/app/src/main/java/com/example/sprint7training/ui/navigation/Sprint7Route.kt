package com.example.sprint7training.ui.navigation

import com.example.sprint7training.R

enum class Sprint7Route(
    val route: String,
    val labelRes: Int
) {
    PRACTICE("practice", R.string.tab_practice),
    PAGER("pager", R.string.tab_pager),
    TABS("tabs", R.string.tab_tabs)
}
