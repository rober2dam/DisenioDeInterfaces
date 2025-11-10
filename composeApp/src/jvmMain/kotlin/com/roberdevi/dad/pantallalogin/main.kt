package com.roberdevi.dad.pantallalogin

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "pantallalogin",
    ) {
        App()
    }
}