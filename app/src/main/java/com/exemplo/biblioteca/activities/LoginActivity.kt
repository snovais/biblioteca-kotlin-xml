package com.exemplo.biblioteca.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.exemplo.biblioteca.databinding.ActivityLoginBinding

/**
 * Tela de Login do aplicativo.
 * Valida usuário e senha fixos (admin / 1234) para fins de demonstração.
 * Utiliza ViewBinding para acesso às views.
 */
class LoginActivity : AppCompatActivity() {

    // ViewBinding gerado automaticamente a partir de activity_login.xml
    private lateinit var binding: ActivityLoginBinding

    // Credenciais fixas para demonstração acadêmica
    private val USUARIO_VALIDO = "admin"
    private val SENHA_VALIDA = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Infla o layout usando ViewBinding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura o clique no botão Entrar
        binding.buttonEntrar.setOnClickListener {
            realizarLogin()
        }
    }

    /**
     * Valida as credenciais inseridas e navega para o MenuActivity se corretas.
     */
    private fun realizarLogin() {
        val usuario = binding.editTextUsuario.text.toString().trim()
        val senha = binding.editTextSenha.text.toString().trim()

        // Validação de campos vazios
        if (usuario.isEmpty()) {
            binding.editTextUsuario.error = "Informe o usuário"
            binding.editTextUsuario.requestFocus()
            return
        }

        if (senha.isEmpty()) {
            binding.editTextSenha.error = "Informe a senha"
            binding.editTextSenha.requestFocus()
            return
        }

        // Verifica as credenciais
        if (usuario == USUARIO_VALIDO && senha == SENHA_VALIDA) {
            // Login bem-sucedido: abre o Menu Principal
            Toast.makeText(this, "Bem-vindo, $usuario!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish() // Encerra o LoginActivity para não voltar com o botão Back
        } else {
            // Credenciais inválidas
            Toast.makeText(this, "Usuário ou senha inválidos!", Toast.LENGTH_LONG).show()
            binding.editTextSenha.text?.clear()
            binding.editTextSenha.requestFocus()
        }
    }
}
