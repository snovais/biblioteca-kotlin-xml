package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityEmprestimoBinding
import com.exemplo.biblioteca.model.Livro
import com.exemplo.biblioteca.model.Usuario

/**
 * Tela de Realização de Empréstimo.
 * Permite selecionar um usuário e um livro disponível para realizar o empréstimo.
 * Utiliza Spinners para seleção e chama DataRepository.realizarEmprestimo().
 */
class EmprestimoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmprestimoBinding

    // Listas filtradas para os spinners
    private var listaUsuarios: List<Usuario> = emptyList()
    private var listaLivrosDisponiveis: List<Livro> = emptyList()

    private var usuarioSelecionado: Usuario? = null
    private var livroSelecionado: Livro? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmprestimoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Realizar Empréstimo"

        carregarDados()

        // Configura o botão de empréstimo
        binding.buttonRealizarEmprestimo.setOnClickListener {
            realizarEmprestimo()
        }
    }

    override fun onResume() {
        super.onResume()
        // Recarrega dados ao voltar para esta tela (caso novo livro/usuário tenha sido cadastrado)
        carregarDados()
    }

    /**
     * Carrega usuários e livros disponíveis nos Spinners.
     */
    private fun carregarDados() {
        listaUsuarios = DataRepository.usuarios.toList()
        // Filtra apenas livros não emprestados
        listaLivrosDisponiveis = DataRepository.livros.filter { !it.emprestado }

        configurarSpinnerUsuarios()
        configurarSpinnerLivros()
    }

    /**
     * Configura o Spinner de usuários.
     */
    private fun configurarSpinnerUsuarios() {
        if (listaUsuarios.isEmpty()) {
            binding.spinnerUsuarios.isEnabled = false
            Toast.makeText(this, "Nenhum usuário cadastrado. Cadastre um usuário primeiro.", Toast.LENGTH_LONG).show()
            return
        }

        val nomes = listaUsuarios.map { it.nome }
        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_item, nomes)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerUsuarios.adapter = adapterSpinner

        binding.spinnerUsuarios.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                usuarioSelecionado = listaUsuarios[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
                usuarioSelecionado = null
            }
        }
    }

    /**
     * Configura o Spinner de livros disponíveis.
     */
    private fun configurarSpinnerLivros() {
        if (listaLivrosDisponiveis.isEmpty()) {
            binding.spinnerLivros.isEnabled = false
            binding.textViewSemLivros.visibility = View.VISIBLE
            return
        }

        binding.textViewSemLivros.visibility = View.GONE
        binding.spinnerLivros.isEnabled = true

        val titulos = listaLivrosDisponiveis.map { "${it.titulo} - ${it.autor}" }
        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_item, titulos)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerLivros.adapter = adapterSpinner

        binding.spinnerLivros.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                livroSelecionado = listaLivrosDisponiveis[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
                livroSelecionado = null
            }
        }
    }

    /**
     * Valida a seleção e realiza o empréstimo via DataRepository.
     */
    private fun realizarEmprestimo() {
        val usuario = usuarioSelecionado
        val livro = livroSelecionado

        if (usuario == null) {
            Toast.makeText(this, "Selecione um usuário!", Toast.LENGTH_SHORT).show()
            return
        }

        if (livro == null) {
            Toast.makeText(this, "Selecione um livro disponível!", Toast.LENGTH_SHORT).show()
            return
        }

        // Tenta realizar o empréstimo no repositório
        val emprestimo = DataRepository.realizarEmprestimo(livro.id, usuario.id)

        if (emprestimo != null) {
            Toast.makeText(
                this,
                "Empréstimo realizado!\n\"${livro.titulo}\" para ${usuario.nome}",
                Toast.LENGTH_LONG
            ).show()
            // Recarrega os livros disponíveis (remove o recém-emprestado)
            carregarDados()
        } else {
            Toast.makeText(this, "Não foi possível realizar o empréstimo.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
