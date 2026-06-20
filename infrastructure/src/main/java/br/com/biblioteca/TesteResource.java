package br.com.biblioteca;

import br.com.biblioteca.domain.modules.livro.entities.LivroID;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

/**
 * @author Haelyton Maicon <haelyton@nexuscloud.com.br>
 * @since 20/06/26
 */
@Path("/teste")
public class TesteResource {

    @GET
    public String teste() {
        LivroID id = LivroID.from(1);
        return "LivroID criado: " + id.getValue();
    }
}