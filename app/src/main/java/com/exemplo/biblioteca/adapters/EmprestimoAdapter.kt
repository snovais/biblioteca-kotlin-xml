package com.exemplo.biblioteca.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.exemplo.biblioteca.databinding.ItemEmprestimoBinding
import com.exemplo.biblioteca.model.Emprestimo

/**
 * Adapter para exibir a lista de Empréstimos em um RecyclerView.
 * Utiliza ViewBinding para acesso seguro às views do item.
 *
 * @param emprestimos Lista de empréstimos a exibir
 */
class EmprestimoAdapter(private val emprestimos: MutableList<Emprestimo>) :
    RecyclerView.Adapter<EmprestimoAdapter.EmprestimoViewHolder>() {

    /**
     * ViewHolder que mantém a referência ao binding do item.
     */
    inner class EmprestimoViewHolder(private val binding: ItemEmprestimoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        /**
         * Vincula os dados do empréstimo às views do item.
         */
        fun bind(emprestimo: Emprestimo) {
            binding.textViewUsuarioEmprestimo.text = "Usuário: ${emprestimo.usuario.nome}"
            binding.textViewLivroEmprestimo.text = "Livro: ${emprestimo.livro.titulo}"
            binding.textViewAutorEmprestimo.text = "Autor: ${emprestimo.livro.autor}"
            binding.textViewDataEmprestimo.text = "Data: ${emprestimo.dataEmprestimo}"
            binding.textViewStatusEmprestimo.text = emprestimo.status
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmprestimoViewHolder {
        val binding = ItemEmprestimoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EmprestimoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EmprestimoViewHolder, position: Int) {
        holder.bind(emprestimos[position])
    }

    override fun getItemCount(): Int = emprestimos.size

    /**
     * Atualiza a lista de empréstimos exibida e notifica o RecyclerView.
     */
    fun atualizarLista(novaLista: List<Emprestimo>) {
        emprestimos.clear()
        emprestimos.addAll(novaLista)
        notifyDataSetChanged()
    }
}
