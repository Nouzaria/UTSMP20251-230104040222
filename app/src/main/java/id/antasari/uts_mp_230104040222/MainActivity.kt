package id.antasari.uts_mp_230104040222

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.antasari.uts_mp_230104040222.ui.theme.UTSMP230104040222Theme

class MainActivity : ComponentActivity() {

    // Inisialisasi UserPreferences
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Buat instance UserPreferences dengan context
        userPreferences = UserPreferences(applicationContext)

        setContent {
            UTSMP230104040222Theme { // Ganti nama tema ini jika beda
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Panggil AppNavigation kita di sini
                    AppNavigation(userPreferences = userPreferences)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UTSMP230104040222Theme {
        Greeting("Android")
    }
}