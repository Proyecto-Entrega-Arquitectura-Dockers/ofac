package edu.javeriana.sso.ofac.ws;

import edu.javeriana.sso.ofac.model.Validacion;
import edu.javeriana.sso.ofac.service.SrvValidacion;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/ofac/validaciones")
public class WSOFAC {

    public record SolicitudValidacion(String cedula) {}
    public record RespuestaValidacion(String idValidacion, String cedula, String estado) {}

    private final SrvValidacion srv;

    public WSOFAC(SrvValidacion srv) {
        this.srv = srv;
    }

    @PostMapping
    public RespuestaValidacion validarCliente(@RequestBody SolicitudValidacion solicitud) {
        if (solicitud == null || solicitud.cedula() == null || solicitud.cedula().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cedula es obligatoria");
        }
        return aRespuesta(srv.validar(solicitud.cedula().trim()));
    }

    @GetMapping("/{idValidacion}")
    public RespuestaValidacion consultarEstado(@PathVariable String idValidacion) {
        return srv.consultarEstado(idValidacion)
                .map(WSOFAC::aRespuesta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "validación no existe"));
    }

    private static RespuestaValidacion aRespuesta(Validacion v) {
        return new RespuestaValidacion(v.getIdValidacion(), v.getCedula(), v.getEstado());
    }
}
