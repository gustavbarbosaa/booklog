package br.com.mentis.logbook.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import br.com.mentis.logbook.domain.Problem
import kotlinx.coroutines.flow.Flow

@Dao
interface ProblemDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(problem: Problem)

    @Update
    suspend fun update(problem: Problem)

    @Delete
    suspend fun delete(problem: Problem)

    @Query("SELECT * FROM problems WHERE id = :id")
    fun getProblem(id: Int): Flow<Problem>

    @Query("SELECT * FROM problems ORDER BY title ASC")
    fun getAllProblems(): Flow<List<Problem>>
}