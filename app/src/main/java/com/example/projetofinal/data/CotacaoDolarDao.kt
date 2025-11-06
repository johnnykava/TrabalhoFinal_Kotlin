package com.example.projetofinal.data

import androidx.room.*
import com.example.projetofinal.model.CotacaoDolar
import kotlinx.coroutines.flow.Flow

@Dao
interface CotacaoDolarDao {

    @Query("SELECT * FROM cotacao_dolar ORDER BY data_hora DESC LIMIT 1")
    fun obterUltimaCotacao(): Flow<CotacaoDolar?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(cotacao: CotacaoDolar)

    @Query("DELETE FROM cotacao_dolar")
    suspend fun limpar()
}