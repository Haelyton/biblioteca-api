package br.com.biblioteca.domain.modules.livro.entities;

import br.com.biblioteca.domain.modules.livro.commands.CreateLivroCommand;
import br.com.biblioteca.domain.modules.livro.commands.UpdateCommandLivro;
import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
@Getter
public class Livro {

    private LivroID id;
    private String titulo;
    private String autor;
    private final String isbn;

    @Builder
    public Livro(final LivroID id,
        final String titulo,
        final String autor,
        final String isbn) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;

        validate();
    }

    public static Livro create(final CreateLivroCommand command) {
        return Livro.builder()
            .id(command.id())
            .titulo(command.titulo())
            .autor(command.autor())
            .isbn(command.isbn())
            .build();
    }

    public void update(UpdateCommandLivro command) {
        this.titulo = command.titulo();
        this.autor = command.autor();
    }

    private void validate() {
        checkTituloConstraints();
        checkAutorConstraints();
        checkIsbnConstraints();
    }

    private void checkTituloConstraints() {
        if (Objects.isNull(titulo) || titulo.isEmpty()) {
            throw new IllegalArgumentException("Título do livro não pode ser nulo");
        }

        if (titulo.length() > 200) {
            throw new IllegalArgumentException("Título do livro não pode ter mais de 200 caracteres");
        }
    }

    private void checkAutorConstraints() {
        if (Objects.isNull(autor) || autor.isEmpty()) {
            throw new IllegalArgumentException("Autor do livro não pode ser nulo");
        }

        if (autor.length() > 100) {
            throw new IllegalArgumentException("Autor do livro não pode ter mais de 100 caracteres");
        }
    }

    private void checkIsbnConstraints() {
        if (Objects.isNull(isbn) || isbn.isEmpty()) {
            throw new IllegalArgumentException("O ISBN do livro não pode ser nulo");
        }

        if (isbn.length() != 13) {
            throw new IllegalArgumentException("O ISBN do livro deve ter 13 digítos exatos");
        }
    }
}
