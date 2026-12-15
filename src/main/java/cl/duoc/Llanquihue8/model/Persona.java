package cl.duoc.Llanquihue8.model;

public abstract class Persona implements Registrable {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }

}
