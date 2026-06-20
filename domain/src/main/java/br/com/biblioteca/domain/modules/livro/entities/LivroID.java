package br.com.biblioteca.domain.modules.livro.entities;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
public class LivroID {

    private final Integer value;

    private LivroID(final Integer value) {
        this.value = value;
    }

    public static LivroID from(final Integer id) {
        return new LivroID(id);
    }

    public Integer getValue() {
        return value;
    }

}
