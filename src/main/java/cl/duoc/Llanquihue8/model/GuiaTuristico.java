package cl.duoc.Llanquihue8.model;

public class GuiaTuristico extends Persona{
    private String idioma;

    public GuiaTuristico(String nombre, String idioma) {
        super(nombre);
        this.idioma = idioma;
    }
    public String getIdioma() {
        return idioma;
    }

    @Override
    public String mostrarResumen() {
        return "Guia:" + getNombre() +" | Idioma:" + idioma;
    }

}
