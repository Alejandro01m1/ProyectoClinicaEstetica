package Controller;


public class PerfilEstetico {
    
    private int idPerfil;
    private String motivoConsulta;
    private String detallesZona;
    private int edad;
    private String genero;
    private String foto;
    private int idtipoPiel;
    private int idpaciente;
        private Pacientes paciente;
    private TipoPiel tipoPiel;

    // Constructor vacío
    public PerfilEstetico() {
    }

    // Constructor completo
    public PerfilEstetico(int idPerfil, String motivoConsulta, String detallesZona, int edad, String genero, String foto, int idtipoPiel, int idpaciente) {
        this.idPerfil = idPerfil;
        this.motivoConsulta = motivoConsulta;
        this.detallesZona = detallesZona;
        this.edad = edad;
        this.genero = genero;
        this.foto = foto;
        this.idtipoPiel = idtipoPiel;
        this.idpaciente = idpaciente;
    }

    // Getters y Setters
    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getDetallesZona() {
        return detallesZona;
    }

    public void setDetallesZona(String detallesZona) {
        this.detallesZona = detallesZona;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public int getIdtipoPiel() {
        return idtipoPiel;
    }

    public void setIdtipoPiel(int idtipoPiel) {
        this.idtipoPiel = idtipoPiel;
    }

    public int getIdpaciente() {
        return idpaciente;
    }

    public void setIdpaciente(int idpaciente) {
        this.idpaciente = idpaciente;
    }

    public Pacientes getPaciente() {
        return paciente;
    }

    public void setPaciente(Pacientes paciente) {
        this.paciente = paciente;
    }

    public TipoPiel getTipoPiel() {
        return tipoPiel;
    }

    public void setTipoPiel(TipoPiel tipoPiel) {
        this.tipoPiel = tipoPiel;
    }
}