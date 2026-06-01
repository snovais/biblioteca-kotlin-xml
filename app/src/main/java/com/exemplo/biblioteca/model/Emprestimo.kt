package com.exemplo.biblioteca.model

/**
 * Modelo de dados para um Empréstimo de livro.
 *
 * @param id             Identificador único
 * @param livro          Livro emprestado (referência ao objeto Livro)
 * @param usuario        Usuário que realizou o empréstimo
 * @param dataEmprestimo Data do empréstimo (formato dd/MM/yyyy)
 * @param status         Status atual: "EMPRESTADO"
 */
data class Emprestimo(
    val id: Int = 0,
    val livro: Livro,
    val usuario: Usuario,
    val dataEmprestimo: String = "",
    val status: String = "EMPRESTADO"
)
