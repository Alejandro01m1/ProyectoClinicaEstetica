package Controller;

import Model.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GestionarTratamientos {

    public boolean agregarTratamiento(String nombre, double precio, String descripcion, int idProfesional) {
        String sql = "INSERT INTO tratamientos (nombreTx, fechaTx, precio, descripcionTx, idProfesional) VALUES (?, NOW(), ?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, descripcion);
            ps.setInt(4, idProfesional);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Tratamientos> listarTratamientos() {
        List<Tratamientos> lista = new ArrayList<>();
        String sql = "SELECT t.*, CONCAT(p.nombreProfesional, ' ', p.apellidoProfesional) AS medico " +
                     "FROM tratamientos t " +
                     "INNER JOIN profesionales p ON t.idProfesional = p.idProfesional " +
                     "ORDER BY t.idTx DESC";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Tratamientos t = new Tratamientos();
                t.setIdTx(rs.getInt("idTx"));
                t.setNombreTx(rs.getString("nombreTx"));
                t.setFechaTx(rs.getTimestamp("fechaTx"));
                t.setPrecio(rs.getDouble("precio"));
                t.setDescripcionTx(rs.getString("descripcionTx"));
                t.setIdProfesional(rs.getInt("idProfesional"));
                
                t.setNombreProfesional(rs.getString("medico")); 
                
                lista.add(t);
            }
        } catch (Throwable e) {
            System.out.println("Aviso: No se pudieron cargar tratamientos de la BD, devolviendo lista vacía de seguridad.");
        }
        return lista;
    }

    public boolean editarTratamiento(int idTx, String nombre, double precio, String descripcion, int idProfesional) {
        String sql = "UPDATE tratamientos SET nombreTx = ?, precio = ?, descripcionTx = ?, idProfesional = ? WHERE idTx = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, descripcion);
            ps.setInt(4, idProfesional);
            ps.setInt(5, idTx);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarTratamiento(int idTx) {
        String sql = "DELETE FROM tratamientos WHERE idTx = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idTx);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}