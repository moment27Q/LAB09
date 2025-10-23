package com.cohaila.lab10.repository
import com.cohaila.lab10.data.dao.InstructorDao
import com.cohaila.lab10.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {
    val instructores = dao.getAllInstructors()

    suspend fun insertar(instructor: Instructor) = dao.insert(instructor)

    suspend fun eliminar(instructor: Instructor) = dao.delete(instructor)

}