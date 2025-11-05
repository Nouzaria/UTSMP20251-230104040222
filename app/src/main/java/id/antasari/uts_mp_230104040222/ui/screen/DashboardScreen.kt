package id.antasari.uts_mp_230104040222.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040222.AppRoutes
import id.antasari.uts_mp_230104040222.UserPreferences
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    navController: NavController,
    userPreferences: UserPreferences,
    username: String // Menerima username dari argumen navigasi
) {
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Tampilkan "Selamat datang, <username>"
        Text(
            text = "Selamat datang, $username",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Tombol "Hapus Data Login / Keluar"
        Button(
            onClick = {
                // Logic: Hapus data di storage
                scope.launch {
                    userPreferences.clearData()
                }

                // Kembali ke Screen 2 (Login)
                // popUpTo(0) akan membersihkan seluruh back stack
                // memastikan user tidak bisa "back" ke dashboard setelah logout.
                navController.navigate(AppRoutes.LOGIN) {
                    popUpTo(0)
                }
            }
        ) {
            Text(text = "Hapus Data Login / Keluar")
        }
    }
}