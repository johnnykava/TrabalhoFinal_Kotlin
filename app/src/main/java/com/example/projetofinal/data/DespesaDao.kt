package com.example.projetofinal.data

import androidx.room.*
import com.example.projetofinal.model.Despesa
import kotlinx.coroutines.flow.Flow

@Dao
interface DespesaDao {

    @Query("SELECT * FROM despesa")
    fun listar(): Flow<List<Despesa>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(despesa: Despesa)

    @Delete
    suspend fun deletar(despesa: Despesa)
}