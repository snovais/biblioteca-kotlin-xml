package com.exemplo.biblioteca.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.exemplo.biblioteca.databinding.ItemUsuarioBinding
import com.exemplo.biblioteca.model.Usuario

/**
 * Adapter para exibir uma lista de Usuários em um RecyclerView.
 * Utiliza ViewBinding para acesso seguro às views do item.
 *
 * @param usuarios Lista de usuários a exibir
 */
class UsuarioAdapter(private val usuarios: MutableList<Usuario>) :
    RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder>() {

    /**
     * ViewHolder que mantém a referência ao binding do item.
     */
    inner class UsuarioViewHolder(private val binding: ItemUsuarioBinding) :
        RecyclerView.ViewHolder(binding.root) {

        /**
         * Vincula os dados do usuário às views do item.
         */
        fun bind(usuario: Usuario) {
            binding.textViewNome.text = usuario.nome
            binding.textViewCpf.text = "CPF: ${usuario.cpf}"
            binding.textViewTelefone.text = "Tel: ${usuario.telefone}"
            binding.textViewEmail.text = "E-mail: ${usuario.email}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsuarioViewHolder {
        val binding = ItemUsuarioBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return UsuarioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UsuarioViewHolder, position: Int) {
        holder.bind(usuarios[position])
    }

    override fun getItemCount(): Int = usuarios.size

    /**
     * Atualiza a lista de usuários exibida e notifica o RecyclerView.
     */
    fun atualizarLista(novaLista: List<Usuario>) {
        usuarios.clear()
        usuarios.addAll(novaLista)
        notifyDataSetChanged()
    }
}
