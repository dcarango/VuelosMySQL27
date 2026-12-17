package repositories;

import dataBase.EmfSingleton;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class VueloRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public List<String> getCodVuelos() throws Exception {
        return emf.createEntityManager().createQuery("from Vuelo v select v.id").getResultList();
    }
}