package org.jetbrains.kotlinconf.utils

import androidx.compose.ui.platform.ClipEntry

expect fun plainTextClipEntry(text: String): ClipEntry
