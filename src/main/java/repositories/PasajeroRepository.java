package repositories;

import dataBase.EmfSingleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

import java.util.List;

public class PasajeroRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public List<String> getNombresPasajeroByVuelo(String codVuelo) {
        EntityManager em = emf.createEntityManager();
        Query selectPasajerosVuelo = em.createQuery("select po.nombre from Pasaje pe INNER join pe.pasajero po where pe.vuelo.id like :codigoVuelo");
        selectPasajerosVuelo.setParameter("codigoVuelo", codVuelo);
        List<String> resultado = selectPasajerosVuelo.getResultList();
        return resultado;
        //return selectPasajerosVuelo.getResultList();
    }
}