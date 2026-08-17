package br.com.mentis.logbook.feature.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.mentis.logbook.core.components.InputTextComponent
import br.com.mentis.logbook.core.components.SelectComponent
import br.com.mentis.logbook.domain.enums.Status
import br.com.mentis.logbook.feature.home.states.ProblemFormState

@Composable
fun ProblemFormComponent(
    initialState: ProblemFormState? = null,
    onCancel: () -> Unit,
    onSave: (ProblemFormState) -> Unit
) {
    var title by remember(initialState) { mutableStateOf(initialState?.title.orEmpty()) }
    var description by remember(initialState) { mutableStateOf(initialState?.description.orEmpty()) }
    var context by remember(initialState) { mutableStateOf(initialState?.context.orEmpty()) }
    var tags by remember(initialState) { mutableStateOf(initialState?.tags?.joinToString(", ").orEmpty()) }
    var titleError by remember { mutableStateOf(false) }
    var descriptionError by remember { mutableStateOf(false) }

    var status by remember(initialState) {
        mutableStateOf(initialState?.status ?: Status.OPEN)
    }

    val statusOptions = remember {
        linkedMapOf(
            "ABERTO" to Status.OPEN,
            "INVESTIGANDO" to Status.INVESTIGATING,
            "RESOLVIDO" to Status.RESOLVED
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = if (initialState == null) "> novo problema" else "> editar problema",
            fontFamily = FontFamily.Monospace,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        FormField(
            label = "TÍTULO"
        ) {
            InputTextComponent(
                value = title,
                onValueChange = {
                    title = it
                    if (titleError && it.isNotBlank()) {
                        titleError = false
                    }
                },
                placeHolder = "Ex: aplicação não inicia",
                isError = titleError
            )

            if (titleError) {
                FieldErrorText(text = "O título é obrigatório.")
            }
        }

        FormField(
            label = "DESCRIÇÃO"
        ) {
            InputTextComponent(
                value = description,
                onValueChange = {
                    description = it
                    if (descriptionError && it.isNotBlank()) {
                        descriptionError = false
                    }
                },
                placeHolder = "Descreva o problema encontrado...",
                singleLine = false,
                minLines = 3,
                isError = descriptionError
            )

            if (descriptionError) {
                FieldErrorText(text = "A descrição é obrigatória.")
            }
        }

        FormField(
            label = "CONTEXTO"
        ) {
            InputTextComponent(
                value = context,
                onValueChange = { context = it },
                placeHolder = "Ex: ambiente local, módulo matrícula"
            )
        }

        FormField(
            label = "TAGS"
        ) {
            InputTextComponent(
                value = tags,
                onValueChange = { tags = it },
                placeHolder = "java, postgres, docker"
            )
        }

        FormField(
            label = "STATUS"
        ) {
            SelectComponent(
                value = statusOptions.entries.first { it.value == status }.key,
                options = statusOptions.keys.toList(),
                onValueChange = {
                    status = statusOptions.getValue(it)
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(4.dp),
            ) {
                Text(
                    text = "[ CANCELAR ]",
                    fontFamily = FontFamily.Monospace
                )
            }

            Button(
                onClick = {
                    titleError = title.isBlank()
                    descriptionError = description.isBlank()

                    if (titleError || descriptionError) {
                        return@Button
                    }

                    onSave(
                        ProblemFormState(
                            id = initialState?.id,
                            title = title.trim(),
                            description = description.trim(),
                            context = context.trim(),
                            tags = tags.split(",").map { it.trim() }.filter { it.isNotEmpty() },
                            status = status
                        )
                    )
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(4.dp),
            ) {
                Text(
                    text = if (initialState == null) "[ SALVAR ]" else "[ ATUALIZAR ]",
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
private fun FieldErrorText(text: String) {
    Text(
        text = text,
        fontFamily = FontFamily.Monospace,
        fontSize = 11.sp,
        color = Color(0xFFB3261E)
    )
}
