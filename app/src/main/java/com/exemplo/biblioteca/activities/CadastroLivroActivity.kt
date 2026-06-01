package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityCadastroLivroBinding
import com.exemplo.biblioteca.model.Livro

/**
 * Tela de Cadastro de Livro.
 * Permite cadastrar um novo livro e armazená-lo na lista em memória.
 */
class CadastroLivroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastroLivroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroLivroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cadastrar Livro"

        // Configura o botão Salvar
        binding.buttonSalvarLivro.setOnClickListener {
            salvarLivro()
        }
    }

    /**
     * Coleta os dados do formulário, valida e salva o livro em memória.
     */
    private fun salvarLivro() {
        val titulo = binding.editTextTitulo.text.toString().trim()
        val autor = binding.editTextAutor.text.toString().trim()
        val editora = binding.editTextEditora.text.toString().trim()
        val ano = binding.editTextAno.text.toString().trim()
        val isbn = binding.editTextIsbn.text.toString().trim()

        // Validação dos campos obrigatórios
        if (titulo.isEmpty()) {
            binding.editTextTitulo.error = "Informe o título"
            binding.editTextTitulo.requestFocus()
            return
        }
        if (autor.isEmpty()) {
            binding.editTextAutor.error = "Informe o autor"
            binding.editTextAutor.requestFocus()
            return
        }
        if (editora.isEmpty()) {
            binding.editTextEditora.error = "Informe a editora"
            binding.editTextEditora.requestFocus()
            return
        }
        if (ano.isEmpty()) {
            binding.editTextAno.error = "Informe o ano de publicação"
            binding.editTextAno.requestFocus()
            return
        }
        if (isbn.isEmpty()) {
            binding.editTextIsbn.error = "Informe o ISBN"
            binding.editTextIsbn.requestFocus()
            return
        }

        // Cria o objeto Livro e salva no repositório em memória
        val livro = Livro(
            titulo = titulo,
            autor = autor,
            editora = editora,
            anoPublicacao = ano,
            isbn = isbn
        )

        DataRepository.adicionarLivro(livro)

        Toast.makeText(this, "Livro \"$titulo\" cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
        limparFormulario()
    }

    /**
     * Limpa todos os campos do formulário após o cadastro.
     */
    private fun limparFormulario() {
        binding.editTextTitulo.text?.clear()
        binding.editTextAutor.text?.clear()
        binding.editTextEditora.text?.clear()
        binding.editTextAno.text?.clear()
        binding.editTextIsbn.text?.clear()
        binding.editTextTitulo.requestFocus()
    }

    // Trata o clique no botão voltar da Toolbar
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
