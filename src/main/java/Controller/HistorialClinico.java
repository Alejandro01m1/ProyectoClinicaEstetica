package Controller;

import java.sql.Timestamp;

public class HistorialClinico {
    private int idHistorial;
    private Timestamp fechaConsulta;
    private String motivo;
    private String diagnostico;
    private String observaciones;
    private int idPerfil;  
    private int idTx;      

 
    private String nombrePaciente; 
    private String nombreTratamiento;

    public HistorialClinico() {
    }

    public int getIdHistorial() { return idHistorial; }
    public void setIdHistorial(int idHistorial) { this.idHistorial = idHistorial; }

    public Timestamp getFechaConsulta() { return fechaConsulta; }
    public void setFechaConsulta(Timestamp fechaConsulta) { this.fechaConsulta = fechaConsulta; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public int getIdPerfil() { return idPerfil; }
    public void setIdPerfil(int idPerfil) { this.idPerfil = idPerfil; }

    public int getIdTx() { return idTx; }
    public void setIdTx(int idTx) { this.idTx = idTx; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }

    public String getNombreTratamiento() { return nombreTratamiento; }
    public void setNombreTratamiento(String nombreTratamiento) { this.nombreTratamiento = nombreTratamiento; }
}