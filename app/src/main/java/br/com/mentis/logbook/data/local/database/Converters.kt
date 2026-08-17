package br.com.mentis.logbook.data.local.database

import androidx.room.TypeConverter
import br.com.mentis.logbook.domain.enums.Status

class Converters {
    @TypeConverter
    fun fromTags(tags: List<String>): String {
        return tags.joinToString(",")
    }

    @TypeConverter
    fun toTags(value: String): List<String> {
        return value
            .split(",")
            .filter { it.isNotBlank() }
    }

    @TypeConverter
    fun fromStatus(status: Status): String {
        return status.name
    }

    @TypeConverter
    fun toStatus(value: String): Status {
        return Status.valueOf(value)
    }
}