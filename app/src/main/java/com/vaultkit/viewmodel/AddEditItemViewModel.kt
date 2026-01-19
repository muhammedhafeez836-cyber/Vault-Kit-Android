package com.vaultkit.viewmodel

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vaultkit.data.model.AttachmentEntity
import com.vaultkit.data.model.VaultItemEntity
import com.vaultkit.data.model.VaultItemType
import com.vaultkit.data.repo.VaultRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class AddEditItemViewModel @Inject constructor(
    private val repository: VaultRepository,
    @ApplicationContext private val context: Context,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val itemId: String = savedStateHandle["id"] ?: "new"
    private val _state = MutableStateFlow(EditItemState())
    val state: StateFlow<EditItemState> = _state

    init {
        if (itemId != "new") {
            viewModelScope.launch {
                val existing = repository.getItemWithAttachments(itemId)
                if (existing != null) {
                    _state.value = EditItemState.from(existing)
                }
            }
        }
    }

    fun update(update: EditItemState.() -> EditItemState) {
        _state.value = _state.value.update()
    }

    fun addAttachment(uri: Uri) {
        val contentResolver = context.contentResolver
        val name = resolveDisplayName(contentResolver, uri)
        val mime = contentResolver.getType(uri) ?: "application/octet-stream"
        val draft = AttachmentDraft(uri.toString(), name, mime)
        _state.value = _state.value.copy(attachments = _state.value.attachments + draft)
    }

    fun removeAttachment(uriString: String) {
        _state.value = _state.value.copy(attachments = _state.value.attachments.filterNot { it.uriString == uriString })
    }

    fun save(onDone: () -> Unit) {
        val current = _state.value
        if (current.title.isBlank()) return
        val now = System.currentTimeMillis()
        val id = if (itemId == "new") UUID.randomUUID().toString() else itemId
        val body = current.toBodyJson()
        val entity = VaultItemEntity(
            id = id,
            type = current.type,
            title = current.title.trim(),
            body = body,
            tags = current.tags.joinToString(","),
            isPinned = current.isPinned,
            isEmergency = current.isEmergency,
            updatedAt = now,
            createdAt = current.createdAt ?: now
        )
        val attachments = current.attachments.map {
            AttachmentEntity(
                id = it.id,
                itemId = id,
                uriString = it.uriString,
                mimeType = it.mimeType,
                displayName = it.displayName,
                createdAt = now
            )
        }
        viewModelScope.launch {
            repository.upsertItem(entity, attachments)
            onDone()
        }
    }

    private fun resolveDisplayName(contentResolver: ContentResolver, uri: Uri): String {
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            val index = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (index >= 0 && it.moveToFirst()) {
                return it.getString(index)
            }
        }
        return uri.lastPathSegment ?: "attachment"
    }
}

data class AttachmentDraft(
    val uriString: String,
    val displayName: String,
    val mimeType: String,
    val id: String = UUID.randomUUID().toString()
)

data class EditItemState(
    val type: VaultItemType = VaultItemType.NOTE,
    val title: String = "",
    val tags: List<String> = emptyList(),
    val isPinned: Boolean = false,
    val isEmergency: Boolean = false,
    val noteBody: String = "",
    val contactPhone: String = "",
    val contactNotes: String = "",
    val credentialUsername: String = "",
    val credentialPassword: String = "",
    val credentialNotes: String = "",
    val credentialRecovery: String = "",
    val documentNotes: String = "",
    val attachments: List<AttachmentDraft> = emptyList(),
    val createdAt: Long? = null
) {
    fun toBodyJson(): String {
        return when (type) {
            VaultItemType.NOTE -> noteBody
            VaultItemType.CONTACT -> JSONObject()
                .put("phone", contactPhone)
                .put("notes", contactNotes)
                .toString()
            VaultItemType.CREDENTIAL -> JSONObject()
                .put("username", credentialUsername)
                .put("password", credentialPassword)
                .put("notes", credentialNotes)
                .put("recovery", credentialRecovery)
                .toString()
            VaultItemType.DOCUMENT -> JSONObject()
                .put("notes", documentNotes)
                .toString()
        }
    }

    companion object {
        fun from(item: com.vaultkit.data.model.VaultItemWithAttachments): EditItemState {
            val entity = item.item
            val tags = entity.tags.split(",").mapNotNull { it.trim().ifBlank { null } }
            return when (entity.type) {
                VaultItemType.NOTE -> {
                    EditItemState(
                        type = entity.type,
                        title = entity.title,
                        tags = tags,
                        isPinned = entity.isPinned,
                        isEmergency = entity.isEmergency,
                        noteBody = entity.body,
                        attachments = item.attachments.map {
                            AttachmentDraft(it.uriString, it.displayName, it.mimeType, it.id)
                        },
                        createdAt = entity.createdAt
                    )
                }
                VaultItemType.CONTACT -> {
                    val json = runCatching { JSONObject(entity.body) }.getOrDefault(JSONObject())
                    EditItemState(
                        type = entity.type,
                        title = entity.title,
                        tags = tags,
                        isPinned = entity.isPinned,
                        isEmergency = entity.isEmergency,
                        contactPhone = json.optString("phone"),
                        contactNotes = json.optString("notes"),
                        attachments = item.attachments.map {
                            AttachmentDraft(it.uriString, it.displayName, it.mimeType, it.id)
                        },
                        createdAt = entity.createdAt
                    )
                }
                VaultItemType.CREDENTIAL -> {
                    val json = runCatching { JSONObject(entity.body) }.getOrDefault(JSONObject())
                    EditItemState(
                        type = entity.type,
                        title = entity.title,
                        tags = tags,
                        isPinned = entity.isPinned,
                        isEmergency = entity.isEmergency,
                        credentialUsername = json.optString("username"),
                        credentialPassword = json.optString("password"),
                        credentialNotes = json.optString("notes"),
                        credentialRecovery = json.optString("recovery"),
                        attachments = item.attachments.map {
                            AttachmentDraft(it.uriString, it.displayName, it.mimeType, it.id)
                        },
                        createdAt = entity.createdAt
                    )
                }
                VaultItemType.DOCUMENT -> {
                    val json = runCatching { JSONObject(entity.body) }.getOrDefault(JSONObject())
                    EditItemState(
                        type = entity.type,
                        title = entity.title,
                        tags = tags,
                        isPinned = entity.isPinned,
                        isEmergency = entity.isEmergency,
                        documentNotes = json.optString("notes"),
                        attachments = item.attachments.map {
                            AttachmentDraft(it.uriString, it.displayName, it.mimeType, it.id)
                        },
                        createdAt = entity.createdAt
                    )
                }
            }
        }
    }
}
