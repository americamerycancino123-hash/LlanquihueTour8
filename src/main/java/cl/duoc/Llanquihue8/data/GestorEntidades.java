package cl.duoc.Llanquihue8.data;

import cl.duoc.Llanquihue8.model.GuiaTuristico;
import cl.duoc.Llanquihue8.model.Registrable;
import cl.duoc.Llanquihue8.model.Vehiculo;
import cl.duoc.Llanquihue8.model.ColaboradorExterno;
import java.util.ArrayList;

public class GestorEntidades {
    private ArrayList<Registrable> entidades=new ArrayList<>();

    // Ejemplo de objetos
    public GestorEntidades(){
    agregar (new GuiaTuristico("Mery Watson","Ingles"));
    agregar (new Vehiculo("TIDE17", 15));
    agregar (new ColaboradorExterno("Juan Rojas", "Sabores del Sur"));

}
    public void agregar (Registrable entidad){
        entidades.add(entidad);

    }

    //Recorre la coleccion
    public String obtenerResumen(){
        String texto="";
        for (Registrable entidad: entidades){
            if (entidad instanceof GuiaTuristico){
                texto+="[¨PERSONAL]";
            } else if (entidad instanceof Vehiculo){
                texto +="[TRANSPORTE]";
            } else if (entidad instanceof ColaboradorExterno){
                texto += "[EXTERNO]";
            }
            texto+= entidad.mostrarResumen() +"\n";
        }
        return texto;
    }
 }
