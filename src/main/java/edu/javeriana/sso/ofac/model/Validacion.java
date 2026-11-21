package edu.javeriana.sso.ofac.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity
public class Validacion {
    @Id
    private String idValidacion;
    private String cedula;
    private String estado;          // APROBADO | RECHAZADO | ENPROCESO
    private Instant creadaEn;
    private Instant resuelveEn;     // solo para ENPROCESO

    protected Validacion() {}

    public Validacion(String idValidacion, String cedula, String estado, Instant creadaEn, Instant resuelveEn) {
        this.idValidacion = idValidacion;
        this.cedula = cedula;
        this.estado = estado;
        this.creadaEn = creadaEn;
        this.resuelveEn = resuelveEn;
    }

    public String getIdValidacion() { return idValidacion; }
    public String getCedula() { return cedula; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Instant getCreadaEn() { return creadaEn; }
    public Instant getResuelveEn() { return resuelveEn; }
}
