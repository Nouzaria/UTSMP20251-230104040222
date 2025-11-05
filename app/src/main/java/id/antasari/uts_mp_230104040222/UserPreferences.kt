package id.antasari.uts_mp_230104040222

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Buat instance DataStore
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "login_prefs")

class UserPreferences(private val context: Context) {

    // Kunci untuk menyimpan username
    private val USERNAME_KEY = stringPreferencesKey("username")

    // Fungsi untuk mendapatkan data username (sebagai Flow)
    val getUsername: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[USERNAME_KEY]
        }

    // Fungsi untuk menyimpan username (suspending function)
    suspend fun saveUsername(username: String) {
        context.dataStore.edit { preferences ->
            preferences[USERNAME_KEY] = username
        }
    }

    // Fungsi untuk menghapus data login (username)
    suspend fun clearData() {
        context.dataStore.edit { preferences ->
            preferences.remove(USERNAME_KEY)
        }
    }
}