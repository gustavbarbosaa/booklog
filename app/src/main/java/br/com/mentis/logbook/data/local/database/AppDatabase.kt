package br.com.mentis.logbook.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import br.com.mentis.logbook.data.local.dao.ProblemDao
import br.com.mentis.logbook.domain.Problem

@Database(
    entities = [Problem::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun problemDao(): ProblemDao
}