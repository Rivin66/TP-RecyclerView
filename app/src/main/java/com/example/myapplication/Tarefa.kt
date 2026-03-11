package com.example.myapplication

data class Tarefa(
    val nome: String,
    val descricao: String,
    var concluida: Boolean = false
)
