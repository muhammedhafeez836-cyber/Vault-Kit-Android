package com.vaultkit.backup

import android.content.Intent
import android.content.Context
import android.net.Uri
import com.vaultkit.data.db.DatabaseProvider
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BackupManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val databaseProvider: DatabaseProvider
) {
    fun exportBackup(targetUri: Uri) {
        val dbFile = context.getDatabasePath(DB_NAME)
        FileInputStream(dbFile).use { input ->
            context.contentResolver.openOutputStream(targetUri)?.use { output ->
                input.copyTo(output)
            }
        }
    }

    fun importBackup(sourceUri: Uri) {
        databaseProvider.close()
        val dbFile = context.getDatabasePath(DB_NAME)
        val tmpFile = File(dbFile.parentFile, "${DB_NAME}.tmp")
        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            FileOutputStream(tmpFile).use { output ->
                input.copyTo(output)
            }
        }
        if (dbFile.exists()) dbFile.delete()
        tmpFile.renameTo(dbFile)
    }

    fun persistReadPermission(uri: Uri) {
        val flags = IntentFlags.READ
        try {
            context.contentResolver.takePersistableUriPermission(uri, flags)
        } catch (_: SecurityException) {
        }
    }

    private object IntentFlags {
        const val READ = Intent.FLAG_GRANT_READ_URI_PERMISSION
    }

    companion object {
        private const val DB_NAME = "vaultkit.db"
    }
}
