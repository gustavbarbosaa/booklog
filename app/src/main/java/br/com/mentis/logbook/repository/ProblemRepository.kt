package br.com.mentis.logbook.repository

import br.com.mentis.logbook.domain.Problem
import kotlinx.coroutines.flow.Flow

interface ProblemRepository {
    fun getAllProblemsStream(): Flow<List<Problem>>

    fun getProblemStream(id: Int): Flow<Problem>

    suspend fun insertProblem(problem: Problem)

    suspend fun deleteProblem(problem: Problem)

    suspend fun updateProblem(problem: Problem)
}