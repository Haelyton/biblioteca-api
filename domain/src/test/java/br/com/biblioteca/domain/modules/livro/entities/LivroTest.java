package br.com.biblioteca.domain.modules.livro.entities;

import br.com.biblioteca.domain.modules.livro.commands.CreateLivroCommand;
import br.com.biblioteca.domain.modules.livro.commands.UpdateCommandLivro;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
@DisplayName("Testes unitários da entidade Livro")
class LivroTest {

    @Test
    @DisplayName("Deve ser possível criar um Livro")
    void shouldBePossibleToCreateABook() {
        final LivroID expectedId = LivroID.unique();
        final String expectedTitulo = "Matéria Escura";
        final String expectedAutor = "Blake Crouch";
        final String expectedIsbn = "1234567891234";

        CreateLivroCommand command = CreateLivroCommand.builder()
            .id(expectedId)
            .titulo(expectedTitulo)
            .autor(expectedAutor)
            .isbn(expectedIsbn)
            .build();

        final var livro = Livro.create(command);

        assertNotNull(livro);
        assertEquals(expectedId, livro.getId());
        assertEquals(expectedTitulo, livro.getTitulo());
        assertEquals(expectedAutor, livro.getAutor());
        assertEquals(expectedIsbn, livro.getIsbn());
    }

    @Test
    @DisplayName("Deve ser possível atualizar um Livro")
    void shouldBeAbleToPossibleUpdateABook() {
        final LivroID expectedId = LivroID.from("8a9d3b8f-1c6e-4b7a-9f2d-5e71c4a8d3b2");
        final String expectedTitulo = "Matéria Escura";
        final String expectedAutor = "Blake Crouch";
        final String expectedIsbn = "1234567891234";

        final var livro = Livro.builder()
            .id(expectedId)
            .titulo("TituloErrado")
            .autor("AutorErrado")
            .isbn(expectedIsbn)
            .build();

        UpdateCommandLivro updateCommandLivro = UpdateCommandLivro.builder()
            .titulo(expectedTitulo)
            .autor(expectedAutor)
            .build();

        livro.update(updateCommandLivro);

        assertNotNull(livro);
        assertEquals(expectedId, livro.getId());
        assertEquals(expectedTitulo, livro.getTitulo());
        assertEquals(expectedAutor, livro.getAutor());
        assertEquals(expectedIsbn, livro.getIsbn());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar quando o título do livro for nulo")
    void shouldNotBeAbleInstanceTituloIsNull() {
        final var expectedErrorMessage = "Título do livro não pode ser nulo";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().titulo(null).build());

        assertEquals(expectedErrorMessage, illegalArgumentException.getMessage());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar quando o título ultrapassar 200 caracteres")
    void shouldNotBePossibleToInstantiateWhenTheTitleExceeds200Characters() {
        final var expectedErroMessage = "Título do livro não pode ter mais de 200 caracteres";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().titulo("1".repeat(201)).build());

        assertEquals(expectedErroMessage, illegalArgumentException.getMessage());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar quando o autor do livro for nulo")
    void shouldNotBeAbleInstanceAutorIsNull() {
        final var expectedErrorMessage = "Autor do livro não pode ser nulo";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().autor(null).build());

        assertEquals(expectedErrorMessage, illegalArgumentException.getMessage());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar quando o autor ultrapassar 100 caracteres")
    void shouldNotBePossibleToInstantiateWhenTheAutorExceeds200Characters() {
        final var expectedErroMessage = "Autor do livro não pode ter mais de 100 caracteres";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().autor("1".repeat(101)).build());

        assertEquals(expectedErroMessage, illegalArgumentException.getMessage());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar quando o ISBN do livro for nulo")
    void shouldNotBeAbleInstanceIsbnIsNull() {
        final var expectedErrorMessage = "O ISBN do livro não pode ser nulo";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().isbn(null).build());

        assertEquals(expectedErrorMessage, illegalArgumentException.getMessage());
    }

    @Test
    @DisplayName("Não deve ser possível instanciar o ISBN quando não tiver 13 digítos exatos")
    void shouldNotBePossibleToInstantiateIsbnWhenItDoesNotHaveExactly13Digits() {
        final var expectedErrorMessage = "O ISBN do livro deve ter 13 digítos exatos";

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class,
            () -> getMock().isbn("14".repeat(14)).build());

        assertEquals(expectedErrorMessage, illegalArgumentException.getMessage());
    }

    private Livro.LivroBuilder getMock() {
        return Livro.builder()
            .id(LivroID.from("8a9d3b8f-1c6e-4b7a-9f2d-5e71c4a8d3b2"))
            .titulo("Matéria Escura")
            .autor("Blake Crouch")
            .isbn("1234567891234");
    }
}