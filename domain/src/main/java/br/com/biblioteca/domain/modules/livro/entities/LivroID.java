package br.com.biblioteca.domain.modules.livro.entities;

import java.util.Objects;
import java.util.UUID;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
public class LivroID {

    private UUID id;

    public LivroID(final UUID id) {
        this.id = id;
    }

    public static LivroID from(final String id) {
        Objects.requireNonNull(id, "Id should not be null");
        return new LivroID(UUID.fromString(id));
    }

    public static LivroID unique() {
        return new LivroID(UUID.randomUUID());
    }
}
