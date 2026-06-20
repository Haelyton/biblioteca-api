package br.com.biblioteca.domain.modules.livro.commands;

import br.com.biblioteca.domain.modules.livro.entities.LivroID;
import lombok.Builder;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
@Builder
public record CreateLivroCommand(
    LivroID id,
    String titulo,
    String autor,
    String isbn
) {
}
