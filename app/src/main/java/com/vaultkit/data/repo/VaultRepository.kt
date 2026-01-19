package com.vaultkit.data.repo

import com.vaultkit.data.db.DatabaseProvider
import com.vaultkit.data.model.AttachmentEntity
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemWithAttachments
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VaultRepository @Inject constructor(
    private val databaseProvider: DatabaseProvider
) {
    private val itemDao get() = databaseProvider.getDatabase().vaultItemDao()
    private val attachmentDao get() = databaseProvider.getDatabase().attachmentDao()

    fun observeItems(): Flow<List<VaultItemEntity>> = itemDao.observeAllItems()

    suspend fun getItemWithAttachments(id: String): VaultItemWithAttachments? {
        return itemDao.getItemWithAttachments(id)
    }

    suspend fun upsertItem(item: VaultItemEntity, attachments: List<AttachmentEntity>) {
        itemDao.upsertItem(item)
        attachmentDao.deleteByItem(item.id)
        if (attachments.isNotEmpty()) {
            attachmentDao.upsertAll(attachments)
        }
    }

    suspend fun deleteItem(item: VaultItemEntity) {
        itemDao.deleteItem(item)
    }
}
