package com.vaultkit.data.db

import android.content.Context
import androidx.room.Room
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DatabaseProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var database: VaultDatabase? = null

    fun open(passphrase: ByteArray): VaultDatabase {
        if (database != null) return database as VaultDatabase
        val hex = passphrase.joinToString(separator = "") { "%02x".format(it) }
        val factory = SupportFactory(SQLiteDatabase.getBytes(hex.toCharArray()))
        database = Room.databaseBuilder(context, VaultDatabase::class.java, DB_NAME)
            .openHelperFactory(factory)
            .fallbackToDestructiveMigration()
            .build()
        return database as VaultDatabase
    }

    fun getDatabase(): VaultDatabase {
        return database ?: error("Database is locked")
    }

    fun close() {
        database?.close()
        database = null
    }

    fun rekey(newPassphrase: ByteArray) {
        val db = database?.openHelper?.writableDatabase ?: return
        val hex = newPassphrase.joinToString(separator = "") { "%02x".format(it) }
        db.execSQL("PRAGMA rekey = \"x'$hex'\"")
    }

    companion object {
        private const val DB_NAME = "vaultkit.db"
    }
}
