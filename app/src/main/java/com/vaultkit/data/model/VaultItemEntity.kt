package com.vaultkit.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vault_items")
data class VaultItemEntity(
    @PrimaryKey val id: String,
    val type: VaultItemType,
    val title: String,
    val body: String,
    val tags: String,
    val isPinned: Boolean,
    val isEmergency: Boolean,
    val updatedAt: Long,
    val createdAt: Long
)
