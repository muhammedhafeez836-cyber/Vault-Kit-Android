package com.vaultkit.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.vaultkit.data.model.AttachmentEntity

@Dao
interface AttachmentDao {
    @Query("SELECT * FROM attachments WHERE itemId = :itemId")
    suspend fun getAttachments(itemId: String): List<AttachmentEntity>

    @Query("DELETE FROM attachments WHERE itemId = :itemId")
    suspend fun deleteByItem(itemId: String)

    @Upsert
    suspend fun upsertAll(attachments: List<AttachmentEntity>)
}
