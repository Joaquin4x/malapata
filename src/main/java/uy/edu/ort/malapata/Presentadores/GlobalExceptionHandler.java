package uy.edu.ort.malapata.Presentadores;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import uy.edu.ort.malapata.excepciones.ApuestaException;
import uy.edu.ort.malapata.excepciones.CarreraException;
import uy.edu.ort.malapata.excepciones.JornadaException;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UsuarioInvalidoException.class)
    public ResponseEntity handleUsuarioInvalidoException(UsuarioInvalidoException ex) {
        return ResponseEntity.status(299).body(ex.getMessage());
    }

    @ExceptionHandler({ ApuestaException.class, CarreraException.class, JornadaException.class })
    public ResponseEntity<String> handleExcepcionDeNegocio(Exception ex) {
        return ResponseEntity.status(299).body(ex.getMessage());
    }
}
