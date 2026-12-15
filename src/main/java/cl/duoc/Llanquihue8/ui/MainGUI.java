package cl.duoc.Llanquihue8.ui;

import cl.duoc.Llanquihue8.data.GestorEntidades;
import cl.duoc.Llanquihue8.model.GuiaTuristico;
import cl.duoc.Llanquihue8.model.Vehiculo;

import javax.swing.*;

public class MainGUI {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        String[]opciones = {"Agregar guia","Agregar vehiculo","Ver registros","Salir"};
        int opcion;

        do {
            opcion= JOptionPane.showOptionDialog(null,"¿Que desea hacer?","LlanquihueTour",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,opciones,null);
            if (opcion==0){
                agregarGuia(gestor);
            }else  if (opcion==1){
                agregarVehiculo(gestor);
            }else   if (opcion==2){
                String resumen = gestor.obtenerResumen();
                System.out.println(resumen);
                JOptionPane.showMessageDialog(null,resumen);
            }
            // Cerrar la ventana devuelve -1

        } while (opcion!= 3 && opcion!= -1);
    }
    private static void agregarGuia(GestorEntidades gestor) {
        String nombre = pedirTexto("Nombre del guia:");
        if (nombre==null)return;

        String idioma = pedirTexto("Idioma que habla:");
        if (idioma == null) return;

        gestor.agregar(new GuiaTuristico(nombre, idioma));
        JOptionPane.showMessageDialog(null,"Guia agregado correctamente");

        }
        private static void agregarVehiculo(GestorEntidades gestor) {
        String patente = pedirTexto("Patente del vehiculo:");
        if (patente == null) return;

        String capStr = pedirTexto("Capacidad del vehiculo:");
        if (capStr == null) return;

        try {
            int capacidad = Integer.parseInt(capStr);
            if (capacidad < 0 || capacidad > 100){
                JOptionPane.showMessageDialog(null,"Capacidad invalida");
                return;
        }
        gestor.agregar(new Vehiculo(patente, capacidad ));
            JOptionPane.showMessageDialog(null,"Vehiculo agregado correctamente");
    }catch (NumberFormatException e){
        JOptionPane.showMessageDialog(null,"Debe ingresar un numero valido");
        }
        }
            private static String pedirTexto(String mensaje) {
                String input = JOptionPane.showInputDialog(null,mensaje);
                if (input == null|| input.trim().isEmpty()) {
                    return null;
    }
                return input.trim();
    }
}