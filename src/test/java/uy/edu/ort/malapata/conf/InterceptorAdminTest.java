package uy.edu.ort.malapata.conf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import uy.edu.ort.malapata.Modelo.Administrador;
import uy.edu.ort.malapata.Modelo.Jugador;
import uy.edu.ort.malapata.dto.DtoUsuario;

class InterceptorAdminTest {

    private final InterceptorAdmin interceptor = new InterceptorAdmin();
    private final MockHttpServletRequest request = new MockHttpServletRequest();
    private final MockHttpServletResponse response = new MockHttpServletResponse();

    @Test
    void rechazaSinSesion() {
        assertFalse(interceptor.preHandle(request, response, this));
        assertEquals(401, response.getStatus());
    }

    @Test
    void rechazaAUnJugador() {
        request.getSession().setAttribute("usuario", new DtoUsuario(new Jugador("ana", "clave", "Ana")));

        assertFalse(interceptor.preHandle(request, response, this));
        assertEquals(401, response.getStatus());
    }

    @Test
    void dejaPasarAlAdministrador() {
        request.getSession().setAttribute("usuario", new DtoUsuario(new Administrador("admin", "clave", "Admin")));

        assertTrue(interceptor.preHandle(request, response, this));
    }
}
