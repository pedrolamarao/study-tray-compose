import androidx.compose.ui.window.Tray
import androidx.compose.ui.window.application
import br.dev.purpura.study.study_tray_compose.generated.resources.Res
import br.dev.purpura.study.study_tray_compose.generated.resources.icon
import org.jetbrains.compose.resources.painterResource

fun main() = application {
    Tray(
        icon = painterResource(Res.drawable.icon),
        menu = {
            Item("Exit", onClick = { exitApplication() })
        }
    )
}
