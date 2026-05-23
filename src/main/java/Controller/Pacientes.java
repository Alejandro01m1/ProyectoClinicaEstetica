package Controller;

/**
 * @author nicolandia
 */
public class Pacientes {
    
    private int Idpaciente;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String direccion;
    private String usuario;
    private String clave;

    // Constructor vacío
    public Pacientes() {
    }

    // Constructor completo
    public Pacientes(int Idpaciente, String cedula, String nombres, String apellidos, String telefono, String direccion, String usuario, String clave) {
        this.Idpaciente = Idpaciente;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.direccion = direccion;
        this.usuario = usuario;
        this.clave = clave;
    }

    // Getters y Setters
    public int getIdpaciente() {
        return Idpaciente;
    }

    public void setIdpaciente(int Idpaciente) {
        this.Idpaciente = Idpaciente;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
}