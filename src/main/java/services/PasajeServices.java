package services;

import dtos.PasajeDTO;
import entities.Pasaje;
import repositories.PasajeRepository;
import repositories.PasajeRepository;

public class PasajeServices {

    public PasajeDTO selectPasaje(PasajeDTO pasajeDTO) {
        PasajeRepository pasajeRepositorio = new PasajeRepository();
        //el servicio devuelve el pasajeDTO completado
        PasajeDTO pasajeCompletado = new PasajeDTO();
        //el repositorio devuelve un Pasaje entity
        Pasaje pasajeEntity = pasajeRepositorio.selectPasaje(pasajeDTO);
        pasajeCompletado.setNombrePasajero(pasajeDTO.getNombrePasajero());
        pasajeCompletado.setCodVuelo(pasajeDTO.getCodVuelo());
        pasajeCompletado.setPrecio(pasajeEntity.getPvp());
        pasajeCompletado.setClase(pasajeEntity.getClase());
        pasajeCompletado.setNumAsiento(pasajeEntity.getNumasiento());
        return pasajeCompletado;
    }

    public String updatePasaje(PasajeDTO pasajeDTO) {
        String mensaje = "";
        PasajeRepository pasajeRepositorio = new PasajeRepository();

        try {
            if (pasajeRepositorio.updatePasajeDAO(pasajeDTO)){
                mensaje = "Actualización realizada.";
            }else{
                mensaje = "NO se pudo actualizar.";
            }
        } catch (Exception e) {
            mensaje = "Problema con la base de datos";
        }
        return mensaje;
    }

    public void borrarPasaje(PasajeDTO pasaje) {
        PasajeRepository pasajeRepositorio = new PasajeRepository();
        pasajeRepositorio.borrarPasajeEntity(pasaje);
    }
}