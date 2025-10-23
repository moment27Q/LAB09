package com.cohaila.lab10.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.cohaila.lab10.data.model.Instructor
import kotlinx.coroutines.flow.Flow
import androidx.room.Delete

@Dao
interface InstructorDao {

    @Insert
    suspend fun insert(instructor: Instructor): Long

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>

    @Delete
    suspend fun delete(instructor: Instructor)
}