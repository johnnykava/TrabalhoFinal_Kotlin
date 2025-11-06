package com.example.projetofinal.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cotacao_dolar")
data class CotacaoDolar(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val valor_dolar: Double,
    val data_hora: Long
)