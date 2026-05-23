package Controller;

public class Profesionales {
    
    private int idProfesional;
    private String nombreProfesional;
    private String apellidoProfesional;
    private String telefonoProfesional;
    private String correoProfesional;
    private String cedulaProfesional;
    private String tipoProfesional; 

    // Constructor vacío
    public Profesionales() {
    }

    // Constructor completo
    public Profesionales(int idProfesional, String nombreProfesional, String apellidoProfesional, String telefonoProfesional, String correoProfesional, String cedulaProfesional, String tipoProfesional) {
        this.idProfesional = idProfesional;
        this.nombreProfesional = nombreProfesional;
        this.apellidoProfesional = apellidoProfesional;
        this.telefonoProfesional = telefonoProfesional;
        this.correoProfesional = correoProfesional;
        this.cedulaProfesional = cedulaProfesional;
        this.tipoProfesional = tipoProfesional;
    }

    // Getters y Setters
    public int getIdProfesional() {
        return idProfesional;
    }

    public void setIdProfesional(int idProfesional) {
        this.idProfesional = idProfesional;
    }

    public String getNombreProfesional() {
        return nombreProfesional;
    }

    public void setNombreProfesional(String nombreProfesional) {
        this.nombreProfesional = nombreProfesional;
    }

    public String getApellidoProfesional() {
        return apellidoProfesional;
    }

    public void setApellidoProfesional(String apellidoProfesional) {
        this.apellidoProfesional = apellidoProfesional;
    }

    public String getTelefonoProfesional() {
        return telefonoProfesional;
    }

    public void setTelefonoProfesional(String telefonoProfesional) {
        this.telefonoProfesional = telefonoProfesional;
    }

    public String getCorreoProfesional() {
        return correoProfesional;
    }

    public void setCorreoProfesional(String correoProfesional) {
        this.correoProfesional = correoProfesional;
    }

    public String getCedulaProfesional() {
        return cedulaProfesional;
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
    }

    public String getTipoProfesional() {
        return tipoProfesional;
    }

    public void setTipoProfesional(String tipoProfesional) {
        this.tipoProfesional = tipoProfesional;
    }
}