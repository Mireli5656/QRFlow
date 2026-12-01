package qrflow.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.ui.graphics.vector.ImageVector
import qrflow.domain.QrType

fun QrType.icon(): ImageVector = when (this) {
    QrType.TEXT -> Icons.Rounded.TextFields
    QrType.URL -> Icons.Rounded.Link
    QrType.EMAIL -> Icons.Rounded.Email
    QrType.PHONE -> Icons.Rounded.Phone
    QrType.SMS -> Icons.Rounded.Sms
    QrType.CONTACT -> Icons.Rounded.Person
    QrType.WIFI -> Icons.Rounded.Wifi
}
