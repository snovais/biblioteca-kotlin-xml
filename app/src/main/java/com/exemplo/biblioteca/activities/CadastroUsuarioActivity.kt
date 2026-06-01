package com.exemplo.biblioteca.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.exemplo.biblioteca.data.DataRepository
import com.exemplo.biblioteca.databinding.ActivityCadastroUsuarioBinding
import com.exemplo.biblioteca.model.Usuario

/**
 * Tela de Cadastro de Usuário.
 * Permite cadastrar um novo usuário e armazená-lo na lista em memória.
 */
class CadastroUsuarioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastroUsuarioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroUsuarioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura a Toolbar com botão de voltar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cadastrar Usuário"

        // Configura o botão Salvar
        binding.buttonSalvarUsuario.setOnClickListener {
            salvarUsuario()
        }
    }

    /**
     * Coleta os dados do formulário, valida e salva o usuário em memória.
     */
    private fun salvarUsuario() {
        val nome = binding.editTextNome.text.toString().trim()
        val cpf = binding.editTextCpf.text.toString().trim()
        val telefone = binding.editTextTelefone.text.toString().trim()
        val email = binding.editTextEmailUsuario.text.toString().trim()

        // Validação dos campos obrigatórios
        if (nome.isEmpty()) {
            binding.editTextNome.error = "Informe o nome"
            binding.editTextNome.requestFocus()
            return
        }
        if (cpf.isEmpty()) {
            binding.editTextCpf.error = "Informe o CPF"
            binding.editTextCpf.requestFocus()
            return
        }
        if (telefone.isEmpty()) {
            binding.editTextTelefone.error = "Informe o telefone"
            binding.editTextTelefone.requestFocus()
            return
        }
        if (email.isEmpty()) {
            binding.editTextEmailUsuario.error = "Informe o e-mail"
            binding.editTextEmailUsuario.requestFocus()
            return
        }

        // Cria o objeto Usuario e salva no repositório em memória
        val usuario = Usuario(
            nome = nome,
            cpf = cpf,
            telefone = telefone,
            email = email
        )

        DataRepository.adicionarUsuario(usuario)

        Toast.makeText(this, "Usuário \"$nome\" cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
        limparFormulario()
    }

    /**
     * Limpa todos os campos do formulário após o cadastro.
     */
    private fun limparFormulario() {
        binding.editTextNome.text?.clear()
        binding.editTextCpf.text?.clear()
        binding.editTextTelefone.text?.clear()
        binding.editTextEmailUsuario.text?.clear()
        binding.editTextNome.requestFocus()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
