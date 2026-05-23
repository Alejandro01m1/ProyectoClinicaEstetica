package Controller;

import Model.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GestionarHistorial {

    public boolean agregarHistorial(String motivo, String diagnostico, String observaciones, int idPerfil, int idTx) throws SQLException {
        String sql = "INSERT INTO historial_clinico (fechaConsulta, motivo, diagnostico, observaciones, IdPerfil, idTx) VALUES (NOW(), ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, motivo);
            ps.setString(2, diagnostico);
            ps.setString(3, observaciones);
            ps.setInt(4, idPerfil);
            ps.setInt(5, idTx);
            return ps.executeUpdate() > 0;
        }
    }

    public List<HistorialClinico> listarHistoriales() throws SQLException {
        List<HistorialClinico> lista = new ArrayList<>();
        String sql = "SELECT h.*, CONCAT(p.nombres, ' ', p.apellidos) AS paciente, t.nombreTx AS tratamiento " +
                     "FROM historial_clinico h " +
                     "INNER JOIN perfil_estetico pe ON h.IdPerfil = pe.IdPerfil " +
                     "INNER JOIN pacientes p ON pe.Idpaciente = p.Idpaciente " +
                     "INNER JOIN tratamientos t ON h.idTx = t.idTx " +
                     "ORDER BY h.idHistorial DESC";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                HistorialClinico h = new HistorialClinico();
                h.setIdHistorial(rs.getInt("idHistorial"));
                h.setFechaConsulta(rs.getTimestamp("fechaConsulta"));
                h.setMotivo(rs.getString("motivo"));
                h.setDiagnostico(rs.getString("diagnostico"));
                h.setObservaciones(rs.getString("observaciones"));
                h.setIdPerfil(rs.getInt("IdPerfil"));
                h.setIdTx(rs.getInt("idTx"));
                h.setNombrePaciente(rs.getString("paciente"));
                h.setNombreTratamiento(rs.getString("tratamiento"));
                lista.add(h);
            }
        } catch (Exception e) {
            System.out.println("Nota: Si la tabla está vacía o faltan llaves, devolvemos lista limpia.");
        }
        return lista;
    }

    public boolean editarHistorial(int idHistorial, String motivo, String diagnostico, String observaciones, int idPerfil, int idTx) throws SQLException {
        String sql = "UPDATE historial_clinico SET motivo = ?, diagnostico = ?, observaciones = ?, IdPerfil = ?, idTx = ? WHERE idHistorial = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, motivo);
            ps.setString(2, diagnostico);
            ps.setString(3, observaciones);
            ps.setInt(4, idPerfil);
            ps.setInt(5, idTx);
            ps.setInt(6, idHistorial);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarHistorial(int idHistorial) throws SQLException {
        String sql = "DELETE FROM historial_clinico WHERE idHistorial = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idHistorial);
            return ps.executeUpdate() > 0;
        }
    }
}