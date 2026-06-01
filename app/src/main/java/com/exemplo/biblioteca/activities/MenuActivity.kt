package com.exemplo.biblioteca.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityMenuBinding

/**
 * Tela do Menu Principal (Dashboard).
 * Exibe cards de navegação para todas as funcionalidades do app.
 * Utiliza ViewBinding e Material Design 3.
 */
class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Gestão de Biblioteca"

        // Atualiza os contadores no dashboard
        atualizarContadores()

        // Configura os cliques nos cards do menu
        configurarBotoes()
    }

    override fun onResume() {
        super.onResume()
        // Atualiza contadores ao retornar para esta tela
        atualizarContadores()
    }

    /**
     * Atualiza os textos de contagem no dashboard.
     */
    private fun atualizarContadores() {
        binding.textViewTotalLivros.text = "${DataRepository.livros.size} livros cadastrados"
        binding.textViewTotalUsuarios.text = "${DataRepository.usuarios.size} usuários cadastrados"
        binding.textViewTotalEmprestimos.text = "${DataRepository.emprestimos.size} empréstimos ativos"
    }

    /**
     * Configura os listeners de clique para cada card/botão do menu.
     */
    private fun configurarBotoes() {
        // Card: Pesquisar Livros
        binding.cardPesquisarLivros.setOnClickListener {
            startActivity(Intent(this, PesquisaLivrosActivity::class.java))
        }

        // Card: Livros Emprestados
        binding.cardLivrosEmprestados.setOnClickListener {
            startActivity(Intent(this, LivrosEmprestadosActivity::class.java))
        }

        // Card: Usuários Cadastrados
        binding.cardUsuariosCadastrados.setOnClickListener {
            startActivity(Intent(this, UsuariosCadastradosActivity::class.java))
        }

        // Card: Cadastrar Livro
        binding.cardCadastrarLivro.setOnClickListener {
            startActivity(Intent(this, CadastroLivroActivity::class.java))
        }

        // Card: Cadastrar Usuário
        binding.cardCadastrarUsuario.setOnClickListener {
            startActivity(Intent(this, CadastroUsuarioActivity::class.java))
        }

        // Card: Realizar Empréstimo
        binding.cardEmprestimo.setOnClickListener {
            startActivity(Intent(this, EmprestimoActivity::class.java))
        }

        // Botão: Sair
        binding.buttonSair.setOnClickListener {
            confirmarSaida()
        }
    }

    /**
     * Exibe um diálogo de confirmação antes de sair do app.
     */
    private fun confirmarSaida() {
        AlertDialog.Builder(this)
            .setTitle("Sair")
            .setMessage("Deseja realmente sair do aplicativo?")
            .setPositiveButton("Sim") { _, _ ->
                finish()
            }
            .setNegativeButton("Não", null)
            .show()
    }
}
