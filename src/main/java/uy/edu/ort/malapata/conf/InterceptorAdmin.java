package uy.edu.ort.malapata.conf;

import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.dto.DtoUsuario;

/** Solo deja pasar a /admin a quien inició sesión como administrador. */
public class InterceptorAdmin implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        HttpSession session = request.getSession(false);
        if (session != null
                && session.getAttribute("usuario") instanceof DtoUsuario usuario
                && usuario.getTipoUsuario().equals("Administrador")) {
            return true;
        }
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return false;
    }
}
