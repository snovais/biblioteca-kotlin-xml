package com.exemplo.biblioteca.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.exemplo.biblioteca.databinding.ItemLivroBinding
import com.exemplo.biblioteca.model.Livro

/**
 * Adapter para exibir uma lista de Livros em um RecyclerView.
 * Utiliza ViewBinding para acesso seguro às views do item.
 */
class LivroAdapter(private val livros: MutableList<Livro>) :
    RecyclerView.Adapter<LivroAdapter.LivroViewHolder>() {

    inner class LivroViewHolder(private val binding: ItemLivroBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(livro: Livro) {
            binding.textViewTitulo.text = livro.titulo
            binding.textViewAutor.text = "Autor: ${livro.autor}"
            binding.textViewEditora.text = "Editora: ${livro.editora} | Ano: ${livro.anoPublicacao}"
            binding.textViewIsbn.text = "ISBN: ${livro.isbn}"

            if (livro.emprestado) {
                binding.textViewStatus.text = "EMPRESTADO"
                binding.textViewStatus.setBackgroundResource(com.exemplo.biblioteca.R.drawable.badge_emprestado)
            } else {
                binding.textViewStatus.text = "DISPONÍVEL"
                binding.textViewStatus.setBackgroundResource(com.exemplo.biblioteca.R.drawable.badge_background)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivroViewHolder {
        val binding = ItemLivroBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return LivroViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LivroViewHolder, position: Int) {
        holder.bind(livros[position])
    }

    override fun getItemCount(): Int = livros.size

    fun atualizarLista(novaLista: List<Livro>) {
        livros.clear()
        livros.addAll(novaLista)
        notifyDataSetChanged()
    }
}
