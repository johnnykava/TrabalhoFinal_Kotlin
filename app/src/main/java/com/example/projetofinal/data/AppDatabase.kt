package com.example.projetofinal.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projetofinal.model.*

@Database(
    entities = [Receita::class, Despesa::class, MetaPoupanca::class, CotacaoDolar::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun receitaDao(): ReceitaDao
    abstract fun despesaDao(): DespesaDao
    abstract fun metaPoupancaDao(): MetaPoupancaDao
    abstract fun cotacaoDolarDao(): CotacaoDolarDao
}