package repositories;

import dataBase.EmfSingleton;
import dtos.PasajeDTO;
import entities.Pasaje;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorLegacyImpl;

import static java.lang.IO.println;

public class PasajeRepository {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public Pasaje selectPasaje(PasajeDTO pasajeDTO) {
        Pasaje pasaje = new Pasaje();
        //empezamos nuevo contexto para recuperar el pasaje
        EntityManager em = emf.createEntityManager();
        Query selectPasaje = em.createQuery("from Pasaje p where p.pasajero.nombre like :nombrePasajero and p.vuelo.id like :codVuelo");
        selectPasaje.setParameter("nombrePasajero", pasajeDTO.getNombrePasajero());
        selectPasaje.setParameter("codVuelo", pasajeDTO.getCodVuelo());
        pasaje = (Pasaje) selectPasaje.getSingleResultOrNull();
        println("espera");
        return pasaje;
    }

    public boolean updatePasajeDAO(PasajeDTO pasajeDTO) throws Exception{
        boolean updateOK = false;
        //necesito recuperar el pasaje a modificar dentro del contexto para poder volcar los cambios
        //en la base de datos dentro del contexto que los modifica
        Pasaje pasaje = new Pasaje();
        EntityManager em = emf.createEntityManager();
        //como voy a modificar la base de datos necesito transacción
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Query selectPasaje = em.createQuery("from Pasaje p where p.pasajero.nombre like :nombrePasajero and p.vuelo.id like :codVuelo");
        selectPasaje.setParameter("nombrePasajero", pasajeDTO.getNombrePasajero());
        selectPasaje.setParameter("codVuelo", pasajeDTO.getCodVuelo());
        pasaje = (Pasaje) selectPasaje.getSingleResultOrNull();
        pasaje.setNumasiento(pasajeDTO.getNumAsiento());
        pasaje.setClase(pasajeDTO.getClase());
        pasaje.setPvp(pasajeDTO.getPrecio());
        tx.commit();
        em.close();
        updateOK = true;
        return updateOK;
    }

    public void borrarPasajeEntity(PasajeDTO pasajeDTO) {
        //necesito recuperar el pasaje a modificar dentro del contexto para poder volcar los cambios
        //en la base de datos dentro del contexto que los modifica
        Pasaje pasaje = new Pasaje();
        EntityManager em = emf.createEntityManager();
        //como voy a modificar la base de datos necesito transacción
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Query selectPasaje = em.createQuery("from Pasaje p where p.pasajero.nombre like :nombrePasajero and p.vuelo.id like :codVuelo");
        selectPasaje.setParameter("nombrePasajero", pasajeDTO.getNombrePasajero());
        selectPasaje.setParameter("codVuelo", pasajeDTO.getCodVuelo());
        pasaje = (Pasaje) selectPasaje.getSingleResultOrNull();
        em.remove(pasaje);
        tx.commit();
        em.close();
    }
}