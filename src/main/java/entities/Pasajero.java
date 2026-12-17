package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PASAJERO")
public class Pasajero {
    @Id
    @Column(name = "COD", nullable = false)
    private Short id;

    @Column(name = "NOMBRE", length = 30)
    private String nombre;

    @Column(name = "TLF", length = 10)
    private String tlf;

    @Column(name = "DIRECCION", length = 40)
    private String direccion;

    @Column(name = "PAIS", length = 15)
    private String pais;

    public Short getId() {
        return id;
    }

    public void setId(Short id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTlf() {
        return tlf;
    }

    public void setTlf(String tlf) {
        this.tlf = tlf;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

}