package br.com.mentis.logbook.data.local.database

import br.com.mentis.logbook.data.local.dao.ProblemDao
import br.com.mentis.logbook.domain.Problem
import br.com.mentis.logbook.repository.ProblemRepository
import kotlinx.coroutines.flow.Flow

class OfflineProblemsRepository(private val problemDao: ProblemDao) : ProblemRepository {
    override fun getAllProblemsStream(): Flow<List<Problem>> = problemDao.getAllProblems()

    override fun getProblemStream(id: Int): Flow<Problem> = problemDao.getProblem(id)

    override suspend fun insertProblem(problem: Problem) =  problemDao.insert(problem)

    override suspend fun deleteProblem(problem: Problem) =  problemDao.delete(problem)

    override suspend fun updateProblem(problem: Problem) = problemDao.update(problem)

}