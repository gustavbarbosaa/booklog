package br.com.mentis.logbook.app.navigation.enums

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(val label: String, val icon: ImageVector, val route: String = "") {
    HOME(
        label = "Home",
        icon = Icons.Filled.Code,
        route = "home"
    )
}