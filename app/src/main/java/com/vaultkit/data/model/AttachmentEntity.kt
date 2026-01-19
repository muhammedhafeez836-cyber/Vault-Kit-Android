package com.vaultkit.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "attachments",
    foreignKeys = [
        ForeignKey(
            entity = VaultItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("itemId")]
)
data class AttachmentEntity(
    @PrimaryKey val id: String,
    val itemId: String,
    val uriString: String,
    val mimeType: String,
    val displayName: String,
    val createdAt: Long
)
