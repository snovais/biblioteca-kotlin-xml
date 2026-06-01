package com.exemplo.biblioteca.model

/**
 * Modelo de dados para um Usuário da biblioteca.
 *
 * @param id        Identificador único (gerado pelo DataRepository)
 * @param nome      Nome completo do usuário
 * @param cpf       CPF do usuário (formato: 000.000.000-00)
 * @param telefone  Telefone de contato
 * @param email     E-mail do usuário
 */
data class Usuario(
    val id: Int = 0,
    val nome: String = "",
    val cpf: String = "",
    val telefone: String = "",
    val email: String = ""
)
