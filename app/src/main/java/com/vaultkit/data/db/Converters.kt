package com.vaultkit.data.db

import androidx.room.TypeConverter
import com.vaultkit.data.model.VaultItemType

class Converters {
    @TypeConverter
    fun toType(value: String): VaultItemType = VaultItemType.valueOf(value)

    @TypeConverter
    fun fromType(type: VaultItemType): String = type.name
}
