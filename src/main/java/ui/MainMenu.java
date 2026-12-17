package ui;

import dtos.PasajeDTO;
import dtos.TripulacionDTO;
import myLib.UserMethods;
import services.PasajeServices;
import services.PasajeroServices;
import services.VueloServices;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;


    public void showMenu(){
        UserMethods userMethods = new UserMethods();
        do{
            userMethods.myPrinter("Elige una opción: ");
            userMethods.myPrinter("1. Listar tripulación de un vuelo");
            userMethods.myPrinter("2. Actualizar un pasaje");
            userMethods.myPrinter("3. Eliminar pasaje");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        }while(!exitMenu);
    }
    private String requestOption(){
        return this.scanner.nextLine();
    }

    private void processOption(String option){
        UserMethods userMethods = new UserMethods();
        VueloServices vueloServices = new VueloServices();
        PasajeroServices pasajeroServices = new PasajeroServices();
        PasajeServices pasajeServices = new PasajeServices();
        switch(option){
            case "0" -> exitMenu = true;
            case "1" -> {
                String codVuelo = userMethods.requestString("Introduce el código del vuelo: ");
                try {
                    ArrayList<TripulacionDTO> tripulantes = vueloServices.tripulacionPorVuelo(codVuelo);
                    userMethods.myPrinter("Tripulación del vuelo "+codVuelo);
                    userMethods.myPrinter(tripulantes.getFirst().getPuesto()+": "+tripulantes.getFirst().getNombre());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            case "2" -> {
                userMethods.myPrinter("Selecciona uno de los siguientes códigos de vuelo: ");
                List<String> vuelos;
                PasajeDTO pasaje = new PasajeDTO();
                boolean codVueloOK = false;
                String codVuelo = "";
                String nombrePasajero = "";
                try {
                    vuelos = vueloServices.codVuelos();
                    for (String vuelo : vuelos){
                        userMethods.myPrinter(vuelo);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                while (!codVueloOK) {
                    codVuelo = userMethods.requestString("Introduce el codigo del vuelo: ");
                    if (vuelos.contains(codVuelo)){
                        codVueloOK = true;
                        pasaje.setCodVuelo(codVuelo);
                    }
                }
                List<String> nombres = pasajeroServices.getNombresByVuelo(codVuelo);
                for (String nombre : nombres){
                    userMethods.myPrinter(nombre);
                }
                while (!nombres.contains(nombrePasajero)){
                    nombrePasajero = userMethods.requestString("Introduce el nombre del pasajero: ");
                }
                pasaje.setNombrePasajero(nombrePasajero);
                userMethods.myPrinter("Pasaje seleccionado correctamente.");
                pasaje = pasajeServices.selectPasaje(pasaje);
                PasajeMenu pasajeMenu = new PasajeMenu();
                pasajeMenu.showMenu(pasaje);
            }
            case "3" -> {
                userMethods.myPrinter("Selecciona uno de los siguientes códigos de vuelo: ");
                List<String> vuelos;
                PasajeDTO pasaje = new PasajeDTO();
                boolean codVueloOK = false;
                String codVuelo = "";
                String nombrePasajero = "";
                try {
                    vuelos = vueloServices.codVuelos();
                    for (String vuelo : vuelos){
                        userMethods.myPrinter(vuelo);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                while (!codVueloOK) {
                    codVuelo = userMethods.requestString("Introduce el codigo del vuelo: ");
                    if (vuelos.contains(codVuelo)){
                        codVueloOK = true;
                        pasaje.setCodVuelo(codVuelo);
                    }
                }
                List<String> nombres = pasajeroServices.getNombresByVuelo(codVuelo);
                for (String nombre : nombres){
                    userMethods.myPrinter(nombre);
                }
                while (!nombres.contains(nombrePasajero)){
                    nombrePasajero = userMethods.requestString("Introduce el nombre del pasajero: ");
                }
                pasaje.setNombrePasajero(nombrePasajero);
                userMethods.myPrinter("Pasaje seleccionado correctamente.");
                pasajeServices.borrarPasaje(pasaje);
                userMethods.myPrinter("borrado.");
            }

            default -> userMethods.myPrinter("Wrong option.");
        }
    }
}