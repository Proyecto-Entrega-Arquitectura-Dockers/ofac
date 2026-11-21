package edu.javeriana.sso.ofac.service;

import edu.javeriana.sso.ofac.model.Validacion;
import edu.javeriana.sso.ofac.repo.RepoListaCedulas;
import edu.javeriana.sso.ofac.repo.RepoValidaciones;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SrvValidacion {

    public static final String APROBADO = "APROBADO";
    public static final String RECHAZADO = "RECHAZADO";
    public static final String ENPROCESO = "ENPROCESO";

    private final RepoListaCedulas repoLista;
    private final RepoValidaciones repoValidaciones;
    private final String prefijoEnProceso;
    private final long retardoSegundos;

    public SrvValidacion(RepoListaCedulas repoLista,
                         RepoValidaciones repoValidaciones,
                         @Value("${ofac.enproceso.prefijo}") String prefijoEnProceso,
                         @Value("${ofac.enproceso.retardo-segundos}") long retardoSegundos) {
        this.repoLista = repoLista;
        this.repoValidaciones = repoValidaciones;
        this.prefijoEnProceso = prefijoEnProceso;
        this.retardoSegundos = retardoSegundos;
    }

    @Transactional
    public Validacion validar(String cedula) {
        Instant ahora = Instant.now();
        String estado;
        Instant resuelveEn = null;
        if (repoLista.existsById(cedula)) {
            estado = RECHAZADO;
        } else if (cedula.startsWith(prefijoEnProceso)) {
            estado = ENPROCESO;
            resuelveEn = ahora.plusSeconds(retardoSegundos);
        } else {
            estado = APROBADO;
        }
        return repoValidaciones.save(
                new Validacion(UUID.randomUUID().toString(), cedula, estado, ahora, resuelveEn));
    }

    /** Reconsulta: una validación ENPROCESO se aprueba cuando vence su retardo. */
    @Transactional
    public Optional<Validacion> consultarEstado(String idValidacion) {
        Optional<Validacion> opt = repoValidaciones.findById(idValidacion);
        opt.ifPresent(v -> {
            if (ENPROCESO.equals(v.getEstado())
                    && v.getResuelveEn() != null
                    && !Instant.now().isBefore(v.getResuelveEn())) {
                v.setEstado(APROBADO);
                repoValidaciones.save(v);
            }
        });
        return opt;
    }
}
