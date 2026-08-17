package br.com.mentis.logbook.feature.home.states

import br.com.mentis.logbook.domain.enums.Status

data class ProblemFormState(
    val id: Int? = null,
    val title: String,
    val description: String,
    val context: String,
    val tags: List<String>,
    val status: Status
)
