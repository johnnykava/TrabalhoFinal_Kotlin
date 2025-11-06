package com.example.projetofinal.data

import androidx.room.*
import com.example.projetofinal.model.Receita
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceitaDao {
    @Query("SELECT * FROM receita")
    fun listar(): Flow<List<Receita>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(receita: Receita)

    @Delete
    suspend fun deletar(receita: Receita)
}