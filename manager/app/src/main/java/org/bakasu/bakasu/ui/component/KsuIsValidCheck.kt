package org.ReBakaSU.ReBakaSU.ui.component

import androidx.compose.runtime.Composable
import org.ReBakaSU.ReBakaSU.domain.model.KernelStatus

@Composable
inline fun KsuIsValid(
    status: KernelStatus,
    content: @Composable () -> Unit,
) {
    if (status.isFullFeatured) {
        content()
    }
}
