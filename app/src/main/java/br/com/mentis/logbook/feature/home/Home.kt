package br.com.mentis.logbook.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.mentis.logbook.core.components.ButtonComponent
import br.com.mentis.logbook.core.components.InputTextComponent
import br.com.mentis.logbook.domain.Problem
import br.com.mentis.logbook.feature.home.components.ProblemCard
import br.com.mentis.logbook.feature.home.components.ProblemFormComponent
import br.com.mentis.logbook.feature.home.states.ProblemFormState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    var title by remember {
        mutableStateOf("")
    }

    var showForm by remember {
        mutableStateOf(false)
    }
    var editingProblem by remember {
        mutableStateOf<Problem?>(null)
    }
    var deletingProblem by remember {
        mutableStateOf<Problem?>(null)
    }

    val viewModel: HomeViewModel = hiltViewModel()
    val problems by viewModel.problems.collectAsState(initial = emptyList())

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "book.log",
                fontFamily = FontFamily.Monospace,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Registro de problemas encontrados no dia a dia.",
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
                color = Color.Gray
            )
        }

        InputTextComponent(
            value = title,
            onValueChange = {
                title = it
                viewModel.updateSearchQuery(it)
            },
            placeHolder = "Buscar problema...",
            icon = Icons.Filled.Search,
            modifier = modifier,
        )

        ButtonComponent(
            text = "Novo Problema",
            icon = Icons.Filled.Add,
            onContinue = {
                editingProblem = null
                showForm = true
            },
            modifier = Modifier.fillMaxWidth()
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = problems,
                key = { problem -> problem.id }
            ) { problem ->
                ProblemCard(
                    problem = problem,
                    onClick = {},
                    onEditClick = {
                        editingProblem = problem
                        showForm = true
                    },
                    onDeleteClick = {
                        deletingProblem = problem
                    }
                )
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = {
                editingProblem = null
                showForm = true
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(48.dp),
            shape = RoundedCornerShape(999.dp),
            containerColor = Color.Black,
            contentColor = Color.White,
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = null
            )
        }
    }

    if (showForm) {
        ModalBottomSheet(
            onDismissRequest = {
                editingProblem = null
                showForm = false
            }
        ) {
            ProblemFormComponent(
                initialState = editingProblem?.toFormState(),
                onCancel = {
                    editingProblem = null
                    showForm = false
                },
                onSave = { formState ->
                    viewModel.saveProblem(formState)
                    editingProblem = null
                    showForm = false
                }
            )
        }
    }

    deletingProblem?.let { problem ->
        AlertDialog(
            onDismissRequest = {
                deletingProblem = null
            },
            title = {
                Text(
                    text = "Excluir registro",
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Deseja excluir o problema \"${problem.title}\"?",
                    fontFamily = FontFamily.Monospace
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteProblem(problem)
                        deletingProblem = null
                    }
                ) {
                    Text(
                        text = "EXCLUIR",
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFFB3261E)
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deletingProblem = null
                    }
                ) {
                    Text(
                        text = "CANCELAR",
                        fontFamily = FontFamily.Monospace,
                        color = Color.Black
                    )
                }
            }
        )
    }
}

private fun Problem.toFormState(): ProblemFormState {
    return ProblemFormState(
        id = id,
        title = title,
        description = description,
        context = context,
        tags = tags,
        status = status
    )
}
