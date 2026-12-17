package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "TRIPULACION")
public class Tripulacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "VUELO_IDENTIFICADOR", nullable = false)
    private Vuelo vueloIdentificador;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PERSONAL_CODIGO", nullable = false)
    private Personal personalCodigo;

    @Column(name = "PUESTO", length = 10)
    private String puesto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Vuelo getVueloIdentificador() {
        return vueloIdentificador;
    }

    public void setVueloIdentificador(Vuelo vueloIdentificador) {
        this.vueloIdentificador = vueloIdentificador;
    }

    public Personal getPersonalCodigo() {
        return personalCodigo;
    }

    public void setPersonalCodigo(Personal personalCodigo) {
        this.personalCodigo = personalCodigo;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

}