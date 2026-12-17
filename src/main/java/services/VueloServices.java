package services;

import dtos.TripulacionDTO;
import entities.Tripulacion;
import repositories.TripulacionRepository;
import repositories.VueloRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class VueloServices {
    public ArrayList<TripulacionDTO> tripulacionPorVuelo(String codVuelo) throws Exception{
        ArrayList<TripulacionDTO> tripulantes = new ArrayList<>();
        TripulacionDTO aux;
        //VueloRepository vueloRepository = new VueloRepository();
        TripulacionRepository tripuRepo = new TripulacionRepository();
        //voy a pedir que me devuelvan la tripulación de un vuelo
        List<Tripulacion> tripulantesEntity = tripuRepo.getTripuByCodVuelo (codVuelo);
        for (Tripulacion tripulante : tripulantesEntity){
            aux = new TripulacionDTO();
            aux.setPuesto(tripulante.getPuesto());
            aux.setNombre(tripulante.getPersonal().getNombre());
            tripulantes.add(aux);
        }
        return tripulantes;
    }

    public List<String> codVuelos() throws Exception{
        VueloRepository vueloRepository = new VueloRepository();
        return vueloRepository.getCodVuelos();
    }
}