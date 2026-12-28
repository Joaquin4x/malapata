package uy.edu.ort.malapata.Modelo;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

class SistemaUsuarioTest {

    private final SistemaUsuario sistema = new SistemaUsuario();
    private final Administrador admin = new Administrador("admin", "clave", "Admin");
    private final Jugador ana = new Jugador("ana", "clave", "Ana");
    private final Jugador beto = new Jugador("beto", "clave", "Beto");

    @BeforeEach
    void cargarUsuarios() {
        sistema.agregar(admin);
        sistema.agregar(ana);
        sistema.agregar(beto);
    }

    @Test
    void ingresaConCredencialesCorrectas() throws UsuarioInvalidoException {
        assertSame(admin, sistema.login("admin", "clave"));
        assertSame(ana, sistema.loginJugador("ana", "clave"));
    }

    @Test
    void rechazaCredencialesIncorrectas() {
        assertThrows(UsuarioInvalidoException.class, () -> sistema.login("admin", "otra"));
        assertThrows(UsuarioInvalidoException.class, () -> sistema.login("nadie", "clave"));
        assertThrows(UsuarioInvalidoException.class, () -> sistema.loginJugador("ana", "otra"));
        assertThrows(UsuarioInvalidoException.class, () -> sistema.loginJugador("admin", "clave"));
    }

    @Test
    void cadaJugadorTieneSuPropioId() throws UsuarioInvalidoException {
        assertNotEquals(ana.getId(), beto.getId());
        assertSame(beto, sistema.buscarJugadorPorId(beto.getId()));
    }
}
