package br.dev.pedrolamarao.study

import androidx.compose.ui.window.Tray
import androidx.compose.ui.window.application
import org.jetbrains.compose.resources.painterResource
import study.generated.resources.Res
import study.generated.resources.icon

fun main() = application {
    Tray(
        icon = painterResource(Res.drawable.icon),
        menu = {
            Item("Exit", onClick = { exitApplication() })
        }
    )
}
