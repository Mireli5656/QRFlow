package qrflow.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import qrflow.domain.QrType

object Routes {
    const val HOME = "home"
    const val GENERATE = "generate"
    const val ARG_TYPE = "type"
    const val GENERATE_PATTERN = "generate?type={type}"
    const val SCAN = "scan"
    const val HISTORY = "history"

    fun generate(type: QrType? = null): String =
        if (type == null) GENERATE else "$GENERATE?$ARG_TYPE=${type.name}"
}

enum class MainTab(
    val route: String,
    val target: String,
    val label: String,
    val icon: ImageVector
) {
    HOME(Routes.HOME, Routes.HOME, "Home", Icons.Rounded.Home),
    GENERATE(Routes.GENERATE_PATTERN, Routes.GENERATE, "Generate", Icons.Rounded.QrCode2),
    SCAN(Routes.SCAN, Routes.SCAN, "Scan", Icons.Rounded.QrCodeScanner),
    HISTORY(Routes.HISTORY, Routes.HISTORY, "History", Icons.Rounded.History)
}

/** Switches bottom-navigation tabs, preserving each tab's state. */
fun NavController.navigateToTab(tab: MainTab) {
    navigate(tab.target) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/** Opens the Generate tab with a specific QR type preselected (e.g. Wi-Fi). */
fun NavController.navigateToGenerate(type: QrType) {
    navigate(Routes.generate(type)) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
    }
}
