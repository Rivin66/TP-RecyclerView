package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(private val listaTarefas: MutableList<Tarefa>) :
    RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    // 1. O ViewHolder segura as referências dos componentes visuais de cada item
    class TarefaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNome: TextView = view.findViewById(R.id.tvNome)
        val tvDescricao: TextView = view.findViewById(R.id.tvDescricao)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnConcluir: Button = view.findViewById(R.id.btnConcluir)
    }

    // 2. Infla o layout XML do item (o passo 2 que você criou)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return TarefaViewHolder(view)
    }

    // 3. Onde a mágica acontece: preenche os dados na tela
    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        val tarefa = listaTarefas[position]

        holder.tvNome.text = tarefa.nome
        holder.tvDescricao.text = tarefa.descricao

        // Lógica de Status Automático
        if (tarefa.concluida) {
            holder.tvStatus.text = "Status: Concluída"
            holder.tvStatus.setTextColor(Color.GREEN)
            holder.btnConcluir.visibility = View.GONE // Esconde o botão se já terminou
        } else {
            holder.tvStatus.text = "Status: Pendente"
            holder.tvStatus.setTextColor(Color.RED)
            holder.btnConcluir.visibility = View.VISIBLE
        }

        // Clique no botão Concluir
        holder.btnConcluir.setOnClickListener {
            tarefa.concluida = true
            // Avisa o Adapter que os dados desse item mudaram para ele se redesenhar
            notifyItemChanged(position)
        }
    }

    // 4. Diz ao RecyclerView quantos itens existem
    override fun getItemCount(): Int = listaTarefas.size
}