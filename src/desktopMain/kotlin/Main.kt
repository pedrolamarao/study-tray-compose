import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Study Tray Compose") {
        MaterialTheme {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Compose Multiplatform 1.10.3 Desktop!")
            }
        }
    }
}
