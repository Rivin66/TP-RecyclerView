package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    // Lista que armazenará nossas tarefas
    private val listaDeTarefas = mutableListOf<Tarefa>()
    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        // Referências dos componentes da tela
        val etNome = findViewById<EditText>(R.id.etNome)
        val etDescricao = findViewById<EditText>(R.id.etDescricao)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val rvTarefas = findViewById<RecyclerView>(R.id.rvTarefas)

        // Configuração do RecyclerView e do Adapter
        adapter = TarefaAdapter(listaDeTarefas)
        rvTarefas.adapter = adapter
        rvTarefas.layoutManager = LinearLayoutManager(this)

        // Ação do Botão Adicionar
        btnAdicionar.setOnClickListener {
            val nome = etNome.text.toString()
            val descricao = etDescricao.text.toString()

            if (nome.isNotEmpty() && descricao.isNotEmpty()) {
                // Criamos a nova tarefa (status pendente é o padrão no data class)
                val novaTarefa = Tarefa(nome, descricao)

                // Adicionamos na lista e avisamos o adapter
                listaDeTarefas.add(novaTarefa)
                adapter.notifyItemInserted(listaDeTarefas.size - 1)

                // Limpamos os campos para a próxima tarefa
                etNome.text.clear()
                etDescricao.text.clear()
                etNome.requestFocus()
            } else {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}