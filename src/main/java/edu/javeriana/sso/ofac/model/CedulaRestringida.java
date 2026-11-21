package edu.javeriana.sso.ofac.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/** Fila de la lista restrictiva (DB_OFAC). */
@Entity
public class CedulaRestringida {
    @Id
    private String cedula;
    private String motivo;

    protected CedulaRestringida() {}

    public CedulaRestringida(String cedula, String motivo) {
        this.cedula = cedula;
        this.motivo = motivo;
    }

    public String getCedula() { return cedula; }
    public String getMotivo() { return motivo; }
}
