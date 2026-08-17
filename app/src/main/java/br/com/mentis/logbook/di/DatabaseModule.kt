package br.com.mentis.logbook.di

import android.content.Context
import androidx.room.Room
import br.com.mentis.logbook.data.local.dao.ProblemDao
import br.com.mentis.logbook.data.local.database.AppDatabase
import br.com.mentis.logbook.data.local.database.OfflineProblemsRepository
import br.com.mentis.logbook.repository.ProblemRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "problem_database"
        ).build()

    @Provides
    fun provideProblemDao(database: AppDatabase): ProblemDao =
        database.problemDao()

    @Provides
    fun provideProblemRepository(problemDao: ProblemDao): ProblemRepository =
        OfflineProblemsRepository(problemDao)
}