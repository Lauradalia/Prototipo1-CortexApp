package cortex.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import cortex.app.ui.CortexApp
import cortex.app.ui.CortexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: CortexViewModel = viewModel()
            CortexTheme(modoOscuro = vm.modoOscuro) {
                CortexApp(vm)
            }
        }
    }
}
