package dev.sufian.trellis

import android.app.Application
import android.content.Context
import android.webkit.WebView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import dev.sufian.trellis.data.db.AppDatabase
import dev.sufian.trellis.engine.AppIcons
import dev.sufian.trellis.engine.AppProfiles
import dev.sufian.trellis.engine.WebLifecycle
import dev.sufian.trellis.engine.cache.CacheManager
import dev.sufian.trellis.engine.userscript.ScriptInstaller
import dev.sufian.trellis.ui.about.Updates
import dev.sufian.trellis.ui.downloads.DownloadFiles
import dev.sufian.trellis.ui.settings.SettingsActivity

class TrellisApplication : Application() {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        dev.sufian.trellis.ui.theme.CosmicAccent.load(this)
        // Kept by versions that opened a closed app on its last page
        deleteSharedPreferences("trellis_last_page")
        // Safe cold-start cache maintenance runs before any WebView opens Chromium SimpleCache FDs
        val autoPurge = getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(SettingsActivity.KEY_AUTO_PURGE, true)
        CacheManager.runStartupMaintenance(this, autoPurge)
        // Lets chrome://inspect see pages in debug builds
        if (BuildConfig.DEBUG) WebView.setWebContentsDebuggingEnabled(true)
        WebLifecycle.install(this)
        WebLifecycle.addBackgroundListener {
            val enabled = getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)
                .getBoolean(SettingsActivity.KEY_AUTO_PURGE, true)
            appScope.launch { CacheManager.checkOnBackgroundIfDue(this@TrellisApplication, enabled) }
        }
        appScope.launch {
            val db = AppDatabase.getInstance(this@TrellisApplication)
            val validAppIds = db.webAppDao().getAll().map { it.id }.toSet()
            val validScriptIds = db.scriptDao().getAll().map { it.id }.toSet()
            db.scriptStorageDao().deleteOrphans()
            db.downloadDao().keepRecent(DownloadFiles.HISTORY_LIMIT)
            ScriptInstaller.pruneOrphans(this@TrellisApplication, validScriptIds)
            AppIcons.pruneOrphans(this@TrellisApplication, validAppIds)
            Updates.cleanupOldApks(this@TrellisApplication)
            db.runMaintenance(forceVacuum = false)
            // ProfileStore requires the main thread
            withContext(Dispatchers.Main) {
                AppProfiles.reconcileProfiles(this@TrellisApplication, validAppIds)
            }
        }
        dev.sufian.trellis.ui.folder.FolderWidgetProvider.watchApps(this)
    }
}
