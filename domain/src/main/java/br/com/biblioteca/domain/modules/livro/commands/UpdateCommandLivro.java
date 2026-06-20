package br.com.biblioteca.domain.modules.livro.commands;

import lombok.Builder;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
@Builder
public record UpdateCommandLivro(
    String titulo,
    String autor
) {
}
