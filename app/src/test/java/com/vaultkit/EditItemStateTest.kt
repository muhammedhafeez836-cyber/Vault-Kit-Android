package com.vaultkit

import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemType
import com.vaultkit.data.model.VaultItemWithAttachments
import com.vaultkit.viewmodel.EditItemState
import org.junit.Assert.assertEquals
import org.junit.Test

class EditItemStateTest {
    @Test
    fun noteBodyRoundTrip() {
        val entity = VaultItemEntity(
            id = "1",
            type = VaultItemType.NOTE,
            title = "Test",
            body = "Body",
            tags = "emergency",
            isPinned = false,
            isEmergency = true,
            updatedAt = 0,
            createdAt = 0
        )
        val state = EditItemState.from(VaultItemWithAttachments(entity, emptyList()))
        assertEquals("Body", state.noteBody)
    }
}
