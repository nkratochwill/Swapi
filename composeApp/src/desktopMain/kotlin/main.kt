import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import java.awt.Dimension

fun main() = application {
    System.setProperty("apple.awt.application.name", "Swapi")
    Window(
        onCloseRequest = ::exitApplication,
        title = "Swapi",
    ) {
        window.minimumSize = Dimension(512, 512)
        App()
    }
}