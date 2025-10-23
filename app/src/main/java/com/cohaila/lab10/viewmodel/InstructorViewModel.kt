package com.cohaila.lab10.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cohaila.lab10.data.db.AppDatabase
import com.cohaila.lab10.data.model.Instructor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.cohaila.lab10.repository.InstructorRepository

class InstructorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InstructorRepository

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)
    }

    val instructores = repository.instructores.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double) {
        viewModelScope.launch {
            repository.insertar(Instructor(nombre = nombre, apellido = apellido, horasDictadas = horas, pagoPorHora = pagoHora))
        }
    }

    fun eliminar(instructor: Instructor) {
        viewModelScope.launch {
            repository.eliminar(instructor)
        }
    }
}