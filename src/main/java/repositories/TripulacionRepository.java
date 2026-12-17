package repositories;

import dataBase.EmfSingleton;
import entities.Tripulacion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

import java.util.List;

public class TripulacionRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public List<Tripulacion> getTripuByCodVuelo(String codVuelo) throws Exception{
        List<Tripulacion> tripuVuelo;
        //empezamos nuestro contexto
        EntityManager em = emf.createEntityManager();
        Query selectTripuVuelo = em.createQuery("SELECT t FROM Vuelo v JOIN v.tripulacion t WHERE v.id = :idVuelo" );
        selectTripuVuelo.setParameter("idVuelo", codVuelo);
        tripuVuelo = (List<Tripulacion>) selectTripuVuelo.getResultList();
        em.close();
        return tripuVuelo;
    }
}