package com.vaultkit.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemWithAttachments
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultItemDao {
    @Query("SELECT * FROM vault_items ORDER BY updatedAt DESC")
    fun observeAllItems(): Flow<List<VaultItemEntity>>

    @Query("SELECT * FROM vault_items WHERE id = :id")
    suspend fun getItem(id: String): VaultItemEntity?

    @Transaction
    @Query("SELECT * FROM vault_items WHERE id = :id")
    suspend fun getItemWithAttachments(id: String): VaultItemWithAttachments?

    @Upsert
    suspend fun upsertItem(item: VaultItemEntity)

    @Delete
    suspend fun deleteItem(item: VaultItemEntity)
}
