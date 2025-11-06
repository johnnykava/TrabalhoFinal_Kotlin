package com.example.projetofinal.data

import androidx.room.*
import com.example.projetofinal.model.MetaPoupanca
import kotlinx.coroutines.flow.Flow

@Dao
interface MetaPoupancaDao {

    @Query("SELECT * FROM meta_poupanca")
    fun listar(): Flow<List<MetaPoupanca>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(meta: MetaPoupanca)

    @Update
    suspend fun atualizar(meta: MetaPoupanca)

    @Delete
    suspend fun deletar(meta: MetaPoupanca)
}