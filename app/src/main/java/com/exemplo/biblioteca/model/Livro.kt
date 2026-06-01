package com.exemplo.biblioteca.model

/**
 * Modelo de dados para um Livro.
 * Data class gera automaticamente equals, hashCode, toString e copy.
 *
 * @param id          Identificador único (gerado pelo DataRepository)
 * @param titulo      Título do livro
 * @param autor       Nome do autor
 * @param editora     Nome da editora
 * @param anoPublicacao Ano de publicação (como String para facilitar exibição)
 * @param isbn        Código ISBN do livro
 * @param emprestado  Indica se o livro está atualmente emprestado
 */
data class Livro(
    val id: Int = 0,
    val titulo: String = "",
    val autor: String = "",
    val editora: String = "",
    val anoPublicacao: String = "",
    val isbn: String = "",
    val emprestado: Boolean = false
)
