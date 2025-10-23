package com.cohaila.lab10.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cohaila.lab10.viewmodel.InstructorViewModel

@Composable
fun InstructorFormScreen(viewModel: InstructorViewModel) {
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var horasDictadas by remember { mutableStateOf("") }
    var pagoPorHora by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Registrar Instructor",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = apellido,
            onValueChange = { apellido = it },
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = horasDictadas,
            onValueChange = { horasDictadas = it },
            label = { Text("Horas dictadas") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = pagoPorHora,
            onValueChange = { pagoPorHora = it },
            label = { Text("Pago por hora (S/.)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (nombre.isNotBlank() && apellido.isNotBlank()
                    && horasDictadas.isNotBlank() && pagoPorHora.isNotBlank()
                ) {
                    viewModel.insertInstructor(
                        apellido = apellido,
                        nombre = nombre,
                        horas = horasDictadas.toInt(),
                        pagoHora = pagoPorHora.toDouble()
                    )
                    nombre = ""
                    apellido = ""
                    horasDictadas = ""
                    pagoPorHora = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar Instructor")
        }
    }
}
