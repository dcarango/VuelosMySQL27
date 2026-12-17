package dtos;

public class PasajeDTO {
    private String codVuelo;
    private String nombrePasajero;
    private Short numAsiento;
    private String clase;
    private Float precio;

    public String getCodVuelo() {
        return codVuelo;
    }

    public void setCodVuelo(String codVuelo) {
        this.codVuelo = codVuelo;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public void setNombrePasajero(String nombrePasajero) {
        this.nombrePasajero = nombrePasajero;
    }

    public Short getNumAsiento() {
        return numAsiento;
    }

    public void setNumAsiento(Short numAsiento) {
        this.numAsiento = numAsiento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Float getPrecio() {
        return precio;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }
}