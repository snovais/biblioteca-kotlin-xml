package com.exemplo.biblioteca.data

import com.exemplo.biblioteca.model.Emprestimo
import com.exemplo.biblioteca.model.Livro
import com.exemplo.biblioteca.model.Usuario
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Repositório central de dados em memória.
 * Utiliza o padrão Singleton (object do Kotlin) para garantir
 * uma única instância durante o ciclo de vida do app.
 * Sem banco de dados, sem Firebase, sem backend.
 */
object DataRepository {

    // Lista mutável de livros cadastrados
    val livros: MutableList<Livro> = mutableListOf()

    // Lista mutável de usuários cadastrados
    val usuarios: MutableList<Usuario> = mutableListOf()

    // Lista mutável de empréstimos realizados
    val emprestimos: MutableList<Emprestimo> = mutableListOf()

    // Contador de IDs para cada entidade
    private var proximoIdLivro = 1
    private var proximoIdUsuario = 1
    private var proximoIdEmprestimo = 1

    // Formato de data padrão
    private val formatoData = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))

    init {
        // Pré-carrega dados de demonstração para facilitar testes
        carregarDadosDemonstracao()
    }

    /**
     * Adiciona um livro na lista em memória.
     */
    fun adicionarLivro(livro: Livro): Livro {
        val novoLivro = livro.copy(id = proximoIdLivro++)
        livros.add(novoLivro)
        return novoLivro
    }

    /**
     * Adiciona um usuário na lista em memória.
     */
    fun adicionarUsuario(usuario: Usuario): Usuario {
        val novoUsuario = usuario.copy(id = proximoIdUsuario++)
        usuarios.add(novoUsuario)
        return novoUsuario
    }

    /**
     * Realiza um empréstimo: marca o livro como emprestado e registra o empréstimo.
     * Retorna null se o livro já estiver emprestado.
     */
    fun realizarEmprestimo(livroId: Int, usuarioId: Int): Emprestimo? {
        val livro = livros.find { it.id == livroId } ?: return null
        val usuario = usuarios.find { it.id == usuarioId } ?: return null

        // Verifica se o livro já está emprestado
        if (livro.emprestado) return null

        // Marca o livro como emprestado
        val indice = livros.indexOf(livro)
        livros[indice] = livro.copy(emprestado = true)

        // Cria o registro de empréstimo
        val emprestimo = Emprestimo(
            id = proximoIdEmprestimo++,
            livro = livros[indice],
            usuario = usuario,
            dataEmprestimo = formatoData.format(Date()),
            status = "EMPRESTADO"
        )
        emprestimos.add(emprestimo)
        return emprestimo
    }

    /**
     * Pesquisa livros pelo título, autor ou ISBN (ignora maiúsculas/minúsculas).
     */
    fun pesquisarLivros(query: String): List<Livro> {
        if (query.isBlank()) return livros.toList()
        val termoBusca = query.trim().lowercase(Locale("pt", "BR"))
        return livros.filter { livro ->
            livro.titulo.lowercase(Locale("pt", "BR")).contains(termoBusca) ||
            livro.autor.lowercase(Locale("pt", "BR")).contains(termoBusca) ||
            livro.isbn.lowercase(Locale("pt", "BR")).contains(termoBusca)
        }
    }

    /**
     * Carrega dados iniciais de demonstração.
     */
    private fun carregarDadosDemonstracao() {
        // Livros de exemplo
        adicionarLivro(Livro(titulo = "Clean Code", autor = "Robert C. Martin", editora = "Prentice Hall", anoPublicacao = "2008", isbn = "9780132350884"))
        adicionarLivro(Livro(titulo = "O Guia do Mochileiro das Galáxias", autor = "Douglas Adams", editora = "Arqueiro", anoPublicacao = "1979", isbn = "9788576571674"))
        adicionarLivro(Livro(titulo = "Design Patterns", autor = "Gang of Four", editora = "Addison-Wesley", anoPublicacao = "1994", isbn = "9780201633610"))
        adicionarLivro(Livro(titulo = "O Poder do Hábito", autor = "Charles Duhigg", editora = "Objetiva", anoPublicacao = "2012", isbn = "9788539004508"))
        adicionarLivro(Livro(titulo = "Kotlin in Action", autor = "Dmitry Jemerov", editora = "Manning", anoPublicacao = "2017", isbn = "9781617293290"))

        // Usuários de exemplo
        adicionarUsuario(Usuario(nome = "Maria Silva", cpf = "123.456.789-00", telefone = "(11) 91234-5678", email = "maria@email.com"))
        adicionarUsuario(Usuario(nome = "João Santos", cpf = "987.654.321-00", telefone = "(11) 99876-5432", email = "joao@email.com"))
        adicionarUsuario(Usuario(nome = "Ana Oliveira", cpf = "456.789.123-00", telefone = "(11) 94567-8912", email = "ana@email.com"))
    }
}
