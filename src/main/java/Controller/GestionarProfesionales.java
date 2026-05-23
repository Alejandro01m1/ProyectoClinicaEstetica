package Controller;

import Model.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarProfesionales {

    public boolean agregarProfesional(String nombre, String apellido, String telefono, String correo, String cedula, String tipo) throws SQLException {
        String sql = "INSERT INTO profesionales (nombreProfesional, apellidoProfesional, telefonoProfesional, correoProfesional, cedulaProfesional, tipoProfesional) VALUES (?,?,?,?,?,?)";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, telefono);
            ps.setString(4, correo);
            ps.setString(5, cedula);
            ps.setString(6, tipo); 
            
            return ps.executeUpdate() > 0;
        }
    }

    public List<Profesionales> listarProfesionales() throws SQLException {
        List<Profesionales> lista = new ArrayList<>();
        String sql = "SELECT * FROM profesionales";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Profesionales prof = new Profesionales();
                prof.setIdProfesional(rs.getInt("idProfesional"));
                prof.setNombreProfesional(rs.getString("nombreProfesional"));
                prof.setApellidoProfesional(rs.getString("apellidoProfesional"));
                prof.setTelefonoProfesional(rs.getString("telefonoProfesional"));
                prof.setCorreoProfesional(rs.getString("correoProfesional"));
                prof.setCedulaProfesional(rs.getString("cedulaProfesional"));
                prof.setTipoProfesional(rs.getString("tipoProfesional"));
                
                lista.add(prof);
            }
        }
        return lista;
    }

    public boolean modificarProfesional(int id, String nombre, String apellido, String telefono, String correo, String cedula, String tipo) throws SQLException {
        String sql = "UPDATE profesionales SET nombreProfesional=?, apellidoProfesional=?, telefonoProfesional=?, correoProfesional=?, cedulaProfesional=?, tipoProfesional=? WHERE idProfesional=?";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, telefono);
            ps.setString(4, correo);
            ps.setString(5, cedula);
            ps.setString(6, tipo);
            ps.setInt(7, id);
            
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarProfesional(int id) throws SQLException {
        String sql = "DELETE FROM profesionales WHERE idProfesional = ?";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}