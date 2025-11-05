package id.antasari.uts_mp_230104040222.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040222.AppRoutes
import id.antasari.uts_mp_230104040222.UserPreferences
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController, userPreferences: UserPreferences) {
    // State untuk menyimpan input user
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }

    // --- TAMBAHAN STATE UNTUK PASSWORD VISIBILITY ---
    // Kita gunakan rememberSaveable agar statusnya tidak reset saat rotasi layar
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    // ----------------------------------------------

    // Mendapatkan context untuk Toast
    val context = LocalContext.current
    // Scope untuk menjalankan coroutine (saat simpan data)
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Form Login Palsu", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Input Username (Tidak berubah)
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        // --- PERUBAHAN PADA INPUT PASSWORD ---
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            // Tentukan transformasi visual berdasarkan state passwordVisible
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            // Tambahkan trailingIcon (ikon di akhir)
            trailingIcon = {
                // Tentukan ikon mana yang akan ditampilkan
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else
                    Icons.Filled.VisibilityOff

                // Teks deskripsi untuk aksesibilitas
                val description = if (passwordVisible) "Sembunyikan password" else "Tampilkan password"

                // Buat ikon yang bisa diklik
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, description)
                }
            }
        )
        // --- AKHIR PERUBAHAN ---

        Spacer(modifier = Modifier.height(16.dp))

        // Checkbox "Ingat saya" (Tidak berubah)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Ingat saya")
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Tombol "Masuk" (Tidak berubah)
        Button(
            onClick = {
                if (username == "mhs" && password == "123") {
                    if (rememberMe) {
                        scope.launch {
                            userPreferences.saveUsername(username)
                        }
                    }
                    navController.navigate(AppRoutes.dashboardScreen(username)) {
                        popUpTo(AppRoutes.LOGIN) { inclusive = true }
                    }
                } else {
                    Toast.makeText(context, "Username atau Password Salah", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Masuk")
        }
    }
}