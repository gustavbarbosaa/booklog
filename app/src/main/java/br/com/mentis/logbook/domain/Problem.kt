package br.com.mentis.logbook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey
import br.com.mentis.logbook.domain.enums.Status

@Entity(tableName = "problems")
data class Problem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val context: String,
    val tags: List<String>,
    val status: Status = Status.OPEN,
    val createdAt: Long = System.currentTimeMillis(),
    val updateAt: Long = System.currentTimeMillis()
)
