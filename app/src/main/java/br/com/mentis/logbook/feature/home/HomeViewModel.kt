package br.com.mentis.logbook.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.mentis.logbook.domain.Problem
import br.com.mentis.logbook.feature.home.states.ProblemFormState
import br.com.mentis.logbook.repository.ProblemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val problemRepository: ProblemRepository
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")

    val problems: StateFlow<List<Problem>> = combine(
        problemRepository.getAllProblemsStream(),
        searchQuery
    ) { problems, query ->
        val normalizedQuery = query.trim()
        if (normalizedQuery.isBlank()) {
            problems
        } else {
            val searchTerm = normalizedQuery.lowercase()
            problems.filter { problem ->
                problem.title.contains(searchTerm, ignoreCase = true) ||
                    problem.description.contains(searchTerm, ignoreCase = true) ||
                    problem.context.contains(searchTerm, ignoreCase = true) ||
                    problem.status.name.contains(searchTerm, ignoreCase = true) ||
                    problem.tags.any { tag ->
                        tag.contains(searchTerm, ignoreCase = true)
                    }
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun updateSearchQuery(query: String) {
        searchQuery.update { query }
    }

    fun saveProblem(formState: ProblemFormState) {
        val problem = Problem(
            id = formState.id ?: 0,
            title = formState.title,
            description = formState.description,
            context = formState.context,
            tags = formState.tags,
            status = formState.status
        )

        viewModelScope.launch {
            if (formState.id == null) {
                problemRepository.insertProblem(problem)
            } else {
                problemRepository.updateProblem(problem)
            }
        }
    }

    fun deleteProblem(problem: Problem) {
        viewModelScope.launch {
            problemRepository.deleteProblem(problem)
        }
    }
}
