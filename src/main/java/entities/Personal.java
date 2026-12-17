package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PERSONAL")
public class Personal {
    @Id
    @Column(name = "CODIGO", nullable = false)
    private Short id;

    @Column(name = "NOMBRE", length = 20)
    private String nombre;

    @Column(name = "CATEGORIA", length = 15)
    private String categoria;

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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

}