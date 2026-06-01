package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.exemplo.biblioteca.adapters.UsuarioAdapter
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityUsuariosCadastradosBinding

/**
 * Tela de Usuários Cadastrados.
 * Exibe todos os usuários cadastrados em um RecyclerView.
 */
class UsuariosCadastradosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUsuariosCadastradosBinding
    private lateinit var adapter: UsuarioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsuariosCadastradosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Usuários Cadastrados"

        configurarRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        // Atualiza a lista ao retornar para a tela
        adapter.atualizarLista(DataRepository.usuarios)
        atualizarMensagemVazia(DataRepository.usuarios.isEmpty())
        binding.textViewContagem.text = "${DataRepository.usuarios.size} usuário(s) cadastrado(s)"
    }

    /**
     * Configura o RecyclerView com a lista de usuários.
     */
    private fun configurarRecyclerView() {
        adapter = UsuarioAdapter(DataRepository.usuarios.toMutableList())
        binding.recyclerViewUsuarios.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewUsuarios.adapter = adapter

        atualizarMensagemVazia(DataRepository.usuarios.isEmpty())
        binding.textViewContagem.text = "${DataRepository.usuarios.size} usuário(s) cadastrado(s)"
    }

    /**
     * Exibe ou oculta a mensagem de lista vazia.
     */
    private fun atualizarMensagemVazia(vazio: Boolean) {
        binding.textViewVazio.visibility = if (vazio) View.VISIBLE else View.GONE
        binding.recyclerViewUsuarios.visibility = if (vazio) View.GONE else View.VISIBLE
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
