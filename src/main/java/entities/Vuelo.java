package entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "VUELO")
public class Vuelo {
    @Id
    @Column(name = "IDENTIFICADOR", nullable = false, length = 10)
    private String identificador;

    @Column(name = "AEROPUERTO_ORIGEN", length = 10)
    private String aeropuertoOrigen;

    @Column(name = "AEROPUERTO_DESTINO", length = 10)
    private String aeropuertoDestino;

    @Column(name = "TIPO_VUELO", length = 15)
    private String tipoVuelo;

    @Column(name = "FECHA_VUELO")
    private LocalDate fechaVuelo;

    @OneToMany(mappedBy = "vuelo")
    private Set<Pasaje> pasajes = new LinkedHashSet<>();

    @OneToMany(mappedBy = "vuelo")
    private Set<Tripulacion> tripulacion = new LinkedHashSet<>();

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public void setAeropuertoOrigen(String aeropuertoOrigen) {
        this.aeropuertoOrigen = aeropuertoOrigen;
    }

    public String getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public void setAeropuertoDestino(String aeropuertoDestino) {
        this.aeropuertoDestino = aeropuertoDestino;
    }

    public String getTipoVuelo() {
        return tipoVuelo;
    }

    public void setTipoVuelo(String tipoVuelo) {
        this.tipoVuelo = tipoVuelo;
    }

    public LocalDate getFechaVuelo() {
        return fechaVuelo;
    }

    public void setFechaVuelo(LocalDate fechaVuelo) {
        this.fechaVuelo = fechaVuelo;
    }

    public Set<Pasaje> getPasajes() {
        return pasajes;
    }

    public void setPasajes(Set<Pasaje> pasajes) {
        this.pasajes = pasajes;
    }

    public Set<Tripulacion> getTripulacion() {
        return tripulacion;
    }

    public void setTripulacion(Set<Tripulacion> tripulacion) {
        this.tripulacion = tripulacion;
    }

}