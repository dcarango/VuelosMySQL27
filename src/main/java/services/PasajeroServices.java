package services;

import repositories.PasajeroRepository;

import java.util.List;

public class PasajeroServices {
    PasajeroRepository pasajeroRepository = new PasajeroRepository();
    public List<String> getNombresByVuelo(String codVuelo) {
        return pasajeroRepository.getNombresPasajeroByVuelo(codVuelo);
    }
}