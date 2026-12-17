package ui;

import dtos.PasajeDTO;
import myLib.UserMethods;
import services.PasajeServices;

import java.util.Scanner;

public class PasajeMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;
    private PasajeDTO pasajeDTO;
    public void showMenu(PasajeDTO pasaje){
        pasajeDTO = pasaje;
        UserMethods userMethods = new UserMethods();
        do{
            userMethods.myPrinter("Elige una opción: ");
            userMethods.myPrinter("1. Actualizar el asiento");
            userMethods.myPrinter("2. Actualizar la clase");
            userMethods.myPrinter("3. Actualizar el precio");
            userMethods.myPrinter("4. Actualizar en base de datos.");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        }while(!exitMenu);
        MainMenu mainMenu =new MainMenu();
        mainMenu.showMenu();
    }
    private String requestOption(){
        return this.scanner.nextLine();
    }

    private void processOption(String option){
        UserMethods userMethods = new UserMethods();
        PasajeServices pasajeServices = new PasajeServices();
        //pasajeDTO = pasajeServices.selectPasaje(pasajeDTO);
        switch(option){
            case "0" -> exitMenu = true;
            case "1" -> {
                userMethods.myPrinter("El asiento actual es: " + pasajeDTO.getNumAsiento());
                pasajeDTO.setNumAsiento(userMethods.requestShort("Introduce el nuevo número de asiento: "));
            }
            case "2" -> {
                userMethods.myPrinter("La clase actual es: "+pasajeDTO.getClase());
                pasajeDTO.setClase(userMethods.requestString("Introduce la nueva clase: "));
            }
            case "3" -> {
                userMethods.myPrinter("El precio actual es: "+pasajeDTO.getPrecio());
                pasajeDTO.setPrecio(userMethods.requestFloat("Introduce el nuevo precio: "));
            }
            case "4" -> {
                userMethods.myPrinter(pasajeServices.updatePasaje(pasajeDTO));
            }

            default -> userMethods.myPrinter("Wrong option.");
        }
    }
}