package cl.duoc.Llanquihue8.model;

public class ColaboradorExterno implements Registrable {
    private String nombre;
    private String empresa;

    public ColaboradorExterno(String nombre, String empresa) {
        this.nombre = nombre;
        this.empresa = empresa;
    }
    public String mostrarResumen(){
        return "Colaborador:" + nombre + " - " + empresa;

    }
}
