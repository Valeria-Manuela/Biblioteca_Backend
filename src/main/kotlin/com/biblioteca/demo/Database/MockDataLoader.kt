package com.biblioteca.demo.Database

import com.biblioteca.demo.Model.Book
import com.biblioteca.demo.Repository.BookRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MockDataLoader {

    @Bean
    fun initDatabase(repository: BookRepository) = CommandLineRunner {
        if (repository.count() == 0L) {
            val mockBooks = listOf(
                Book("O Alquimista", "Paulo Coelho", "https://covers.openlibrary.org/b/id/14578117-L.jpg", "Uma jornada espiritual de autodescoberta."),
                Book("1984", "George Orwell", "https://covers.openlibrary.org/b/id/14532130-L.jpg", "Uma distopia clássica sobre vigilância e controle."),
                Book("Dom Casmurro", "Machado de Assis", "https://covers.openlibrary.org/b/id/12836254-L.jpg", "A dúvida imortal: Capitu traiu ou não Bentinho?"),
                Book("O Pequeno Príncipe", "Antoine de Saint-Exupéry", "https://covers.openlibrary.org/b/id/14595286-L.jpg", "Uma fábula poética sobre amizade e natureza humana."),
                Book("Kotlin in Action", "Dmitry Jemerov", "https://covers.openlibrary.org/b/id/8301775-L.jpg", "O guia essencial para aprender Kotlin moderno."),
                Book("Clean Code", "Robert C. Martin", "https://covers.openlibrary.org/b/id/14467576-L.jpg", "As melhores práticas para escrever código legível."),
                Book("O Senhor dos Anéis", "J.R.R. Tolkien", "https://covers.openlibrary.org/b/id/12814120-L.jpg", "A maior jornada épica da literatura fantástica."),
                Book("Harry Potter", "J.K. Rowling", "https://covers.openlibrary.org/b/id/14545129-L.jpg", "O menino que sobreviveu e descobriu um mundo de magia."),
                Book("A Menina que Roubava Livros", "Markus Zusak", "https://covers.openlibrary.org/b/id/14594239-L.jpg", "Uma história emocionante narrada pela Morte."),
                Book("O Código Da Vinci", "Dan Brown", "https://covers.openlibrary.org/b/id/12976763-L.jpg", "Um thriller eletrizante envolvendo a Igreja e a arte."),
                Book("Cem Anos de Solidão", "Gabriel García Márquez", "https://covers.openlibrary.org/b/id/12818762-L.jpg", "A saga multigeracional da família Buendía em Macondo."),
                Book("A Revolução dos Bichos", "George Orwell", "https://covers.openlibrary.org/b/id/14603613-L.jpg", "Uma alegoria afiada sobre o poder e a corrupção."),
                Book("O Hobbit", "J.R.R. Tolkien", "https://covers.openlibrary.org/b/id/14526279-L.jpg", "As aventuras de Bilbo Bolseiro antes do Anel."),
                Book("Crime e Castigo", "Fiódor Dostoiévski", "https://covers.openlibrary.org/b/id/14515546-L.jpg", "O dilema moral de um jovem assassino em busca de redenção."),
                Book("Orgulho e Preconceito", "Jane Austen", "https://covers.openlibrary.org/b/id/14614761-L.jpg", "O clássico embate entre Elizabeth Bennet e Mr. Darcy."),
                Book("O Sol é para Todos", "Harper Lee", "https://covers.openlibrary.org/b/id/14603373-L.jpg", "Um olhar sensível sobre injustiça racial e coragem."),
                Book("Admirável Mundo Novo", "Aldous Huxley", "https://covers.openlibrary.org/b/id/12920215-L.jpg", "Uma sociedade moldada pela engenharia genética e controle social."),
                Book("Sapiens", "Yuval Noah Harari", "https://covers.openlibrary.org/b/id/12861596-L.jpg", "Uma investigação fascinante sobre a evolução humana."),
                Book("O Poder do Hábito", "Charles Duhigg", "https://covers.openlibrary.org/b/id/12635951-L.jpg", "Como funcionam os hábitos e como podemos mudá-los."),
                Book("A Culpa é das Estrelas", "John Green", "https://covers.openlibrary.org/b/id/12741913-L.jpg", "A jornada emocionante de dois jovens lutando contra o câncer.")
            )

            repository.saveAll(mockBooks)
            println("✅ Sucesso: 20 capas REAIS e otimizadas carregadas!")
        }
    }
}