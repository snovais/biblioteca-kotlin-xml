package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.exemplo.biblioteca.adapters.LivroAdapter
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityPesquisaLivrosBinding

/**
 * Tela de Pesquisa de Livros.
 * Permite pesquisar livros por título, autor ou ISBN em tempo real.
 * Utiliza RecyclerView com LivroAdapter para exibir os resultados.
 */
class PesquisaLivrosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPesquisaLivrosBinding
    private lateinit var adapter: LivroAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPesquisaLivrosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Pesquisar Livros"

        // Inicializa o RecyclerView com todos os livros
        configurarRecyclerView()

        // Configura a pesquisa em tempo real
        configurarPesquisa()
    }

    /**
     * Configura o RecyclerView com LinearLayoutManager e o adapter de livros.
     */
    private fun configurarRecyclerView() {
        adapter = LivroAdapter(DataRepository.livros.toMutableList())
        binding.recyclerViewLivros.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewLivros.adapter = adapter

        atualizarMensagemVazia(DataRepository.livros.isEmpty())
    }

    /**
     * Adiciona um TextWatcher ao campo de pesquisa para filtrar em tempo real.
     */
    private fun configurarPesquisa() {
        binding.editTextPesquisa.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val query = s.toString()
                val resultados = DataRepository.pesquisarLivros(query)
                adapter.atualizarLista(resultados)

                // Exibe mensagem quando não há resultados
                atualizarMensagemVazia(resultados.isEmpty())

                // Atualiza o contador de resultados
                binding.textViewContagem.text = "${resultados.size} livro(s) encontrado(s)"
            }
        })

        // Exibe contagem inicial
        binding.textViewContagem.text = "${DataRepository.livros.size} livro(s) encontrado(s)"
    }

    /**
     * Exibe ou oculta a mensagem de lista vazia.
     */
    private fun atualizarMensagemVazia(vazio: Boolean) {
        binding.textViewVazio.visibility = if (vazio) View.VISIBLE else View.GONE
        binding.recyclerViewLivros.visibility = if (vazio) View.GONE else View.VISIBLE
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
