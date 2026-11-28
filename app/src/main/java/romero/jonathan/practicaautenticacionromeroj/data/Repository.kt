package romero.jonathan.practicaautenticacionromeroj.data

import romero.jonathan.practicaautenticacionromeroj.CursoFirebaseApp.Companion.context
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings
import kotlinx.coroutines.tasks.await

class Repository {

    companion object {
        const val MIN_VERSION = "min_version"
    }

    private val remoteConfig: FirebaseRemoteConfig = Firebase.remoteConfig.apply {
        setConfigSettingsAsync(remoteConfigSettings { minimumFetchIntervalInSeconds = 30 })
    }

    suspend fun getMinAllowedVersion(): List<Int> {
        try {
            remoteConfig.fetchAndActivate().await()
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: com.google.firebase.FirebaseException) {
            android.util.Log.w("RemoteConfig", "Using cached configuration", e)
        }
        val minVersion = remoteConfig.getString(MIN_VERSION)
        return if (minVersion.isBlank()) listOf(0, 0, 0)
        else minVersion.split(".").map { it.toIntOrNull() ?: return listOf(0, 0, 0) }
    }

    fun getCurrentVersion(): List<Int> {
        return try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            packageInfo.versionName.orEmpty().split(".").map { it.toInt() }
        } catch (e: Exception) {
            listOf(0, 0, 0)
        }
    }
}