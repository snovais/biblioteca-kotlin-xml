package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.exemplo.biblioteca.adapters.EmprestimoAdapter
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityLivrosEmprestadosBinding

/**
 * Tela de Livros Emprestados.
 * Exibe todos os empréstimos realizados com nome do usuário, livro,
 * data do empréstimo e status "EMPRESTADO".
 */
class LivrosEmprestadosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLivrosEmprestadosBinding
    private lateinit var adapter: EmprestimoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLivrosEmprestadosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Livros Emprestados"

        configurarRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        // Atualiza a lista ao retornar para a tela
        adapter.atualizarLista(DataRepository.emprestimos)
        atualizarMensagemVazia(DataRepository.emprestimos.isEmpty())
        binding.textViewContagem.text = "${DataRepository.emprestimos.size} empréstimo(s) ativo(s)"
    }

    /**
     * Configura o RecyclerView com a lista de empréstimos.
     */
    private fun configurarRecyclerView() {
        adapter = EmprestimoAdapter(DataRepository.emprestimos.toMutableList())
        binding.recyclerViewEmprestimos.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewEmprestimos.adapter = adapter

        atualizarMensagemVazia(DataRepository.emprestimos.isEmpty())
        binding.textViewContagem.text = "${DataRepository.emprestimos.size} empréstimo(s) ativo(s)"
    }

    /**
     * Exibe ou oculta a mensagem de lista vazia.
     */
    private fun atualizarMensagemVazia(vazio: Boolean) {
        binding.textViewVazio.visibility = if (vazio) View.VISIBLE else View.GONE
        binding.recyclerViewEmprestimos.visibility = if (vazio) View.GONE else View.VISIBLE
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
