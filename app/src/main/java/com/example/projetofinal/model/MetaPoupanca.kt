package com.example.projetofinal.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meta_poupanca")
data class MetaPoupanca(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val meta_valor: Double,
    val valor_atual: Double,
    val prazo: Int
)