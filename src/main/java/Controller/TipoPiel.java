package Controller;


public class TipoPiel {
    
    private int IdtipoPiel;
    private String nombre;

    // Constructor vacío
    public TipoPiel() {
    }

    // Constructor completo
    public TipoPiel(int IdtipoPiel, String nombre) {
        this.IdtipoPiel = IdtipoPiel;
        this.nombre = nombre;
    }

    // Getters y Setters
    public int getIdtipoPiel() {
        return IdtipoPiel;
    }

    public void setIdtipoPiel(int IdtipoPiel) {
        this.IdtipoPiel = IdtipoPiel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}