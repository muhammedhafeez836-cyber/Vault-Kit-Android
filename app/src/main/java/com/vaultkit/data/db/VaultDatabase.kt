package com.vaultkit.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.vaultkit.data.dao.AttachmentDao
import com.vaultkit.data.dao.VaultItemDao
import com.vaultkit.data.model.AttachmentEntity
import com.vaultkit.data.model.VaultItemEntity

@Database(
    entities = [VaultItemEntity::class, AttachmentEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class VaultDatabase : RoomDatabase() {
    abstract fun vaultItemDao(): VaultItemDao
    abstract fun attachmentDao(): AttachmentDao
}
