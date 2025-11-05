package id.antasari.uts_mp_230104040222.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040222.AppRoutes
import id.antasari.uts_mp_230104040222.UserPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.firstOrNull

@Composable
fun SplashScreen(navController: NavController, userPreferences: UserPreferences) {

    // Sesuai ketentuan: Gunakan LaunchedEffect untuk cek data saat pertama load
    LaunchedEffect(key1 = true) {

        // Tambahkan delay 2 detik (2000 milidetik)
        delay(2000L)

        // Sisa logika tetap sama
        val savedUsername = userPreferences.getUsername.firstOrNull()

        if (savedUsername.isNullOrEmpty()) {
            navController.navigate(AppRoutes.LOGIN) {
                popUpTo(AppRoutes.SPLASH) { inclusive = true }
            }
        } else {
            navController.navigate(AppRoutes.dashboardScreen(savedUsername)) {
                popUpTo(AppRoutes.SPLASH) { inclusive = true }
            }
        }
    }

    // Tampilan loading sederhana
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            // Pusatkan item di dalam Column secara horizontal
            horizontalAlignment = Alignment.CenterHorizontally,
            // Pusatkan item di dalam Column secara vertikal
            verticalArrangement = Arrangement.Center
        ) {
            // Icon loading
            CircularProgressIndicator()

            // Beri jarak antara icon dan teks
            Spacer(modifier = Modifier.height(16.dp))

            // Tambahkan teks "Welcome"
            Text(
                text = "Welcome",
                style = MaterialTheme.typography.titleLarge // bisa ganti stylenya
            )
        }
    }
}