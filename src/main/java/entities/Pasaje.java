package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "PASAJE")
public class Pasaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PASAJERO_COD", nullable = false)
    private Pasajero pasajeroCod;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDENTIFICADOR", nullable = false)
    private Vuelo identificador;

    @Column(name = "NUMASIENTO")
    private Short numasiento;

    @Column(name = "CLASE", length = 10)
    private String clase;

    @Column(name = "PVP")
    private Float pvp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Pasajero getPasajeroCod() {
        return pasajeroCod;
    }

    public void setPasajeroCod(Pasajero pasajeroCod) {
        this.pasajeroCod = pasajeroCod;
    }

    public Vuelo getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Vuelo identificador) {
        this.identificador = identificador;
    }

    public Short getNumasiento() {
        return numasiento;
    }

    public void setNumasiento(Short numasiento) {
        this.numasiento = numasiento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Float getPvp() {
        return pvp;
    }

    public void setPvp(Float pvp) {
        this.pvp = pvp;
    }

}