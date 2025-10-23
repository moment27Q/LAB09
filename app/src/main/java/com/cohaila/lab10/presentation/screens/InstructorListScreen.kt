package com.cohaila.lab10.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cohaila.lab10.viewmodel.InstructorViewModel
import com.cohaila.lab10.data.model.Instructor

@Composable
fun InstructorListScreen(viewModel: InstructorViewModel) {
    val instructoresState = viewModel.instructores.collectAsState(initial = emptyList())
    val instructores = instructoresState.value

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Lista de Instructores",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(instructores) { instructor ->
                InstructorCard(
                    instructor = instructor,
                    onEliminar = { viewModel.eliminar(instructor) }
                )
                Divider(modifier = Modifier.padding(vertical = 4.dp))
            }
        }
    }
}

@Composable
fun InstructorCard(instructor: Instructor, onEliminar: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "${instructor.apellido}, ${instructor.nombre}",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Horas dictadas: ${instructor.horasDictadas}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Pago por hora: S/. ${instructor.pagoPorHora}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Button(onClick = onEliminar) {
                Text("Eliminar")
            }
        }
    }
}
