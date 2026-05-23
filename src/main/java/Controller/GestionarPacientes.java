package Controller;

import Model.ConexionBD; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GestionarPacientes {

    // 1. MÉTODO PARA AGREGAR PACIENTE
    public boolean agregarPaciente(String cedula, String nombres, String apellidos, String telefono, String direccion) throws SQLException {
        String sql = "INSERT INTO pacientes (cedula, nombres, apellidos, telefono, direccion) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, cedula);
            ps.setString(2, nombres);
            ps.setString(3, apellidos);
            ps.setString(4, telefono);
            ps.setString(5, direccion);
            
            return ps.executeUpdate() > 0;
        }
    }

    // 2. MÉTODO PARA LISTAR TODOS LOS PACIENTES
    public List<Pacientes> listarPacientes() throws SQLException {
        List<Pacientes> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Pacientes pac = new Pacientes();
                pac.setIdpaciente(rs.getInt("Idpaciente")); 
                pac.setCedula(rs.getString("cedula"));
                pac.setNombres(rs.getString("nombres"));
                pac.setApellidos(rs.getString("apellidos"));
                pac.setTelefono(rs.getString("telefono"));
                pac.setDireccion(rs.getString("direccion"));
                
                lista.add(pac);
            }
        }
        return lista;
    }

    // 3. MÉTODO PARA ELIMINAR PACIENTE
    public boolean eliminarPaciente(int idPaciente) throws SQLException {
        String sql = "DELETE FROM pacientes WHERE Idpaciente = ?";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idPaciente);
            return ps.executeUpdate() > 0;
        }
    }

    // 4. MÉTODO PARA EDITAR PACIENTE 
    public boolean editarPaciente(int idPaciente, String cedula, String nombres, String apellidos, String telefono, String direccion) throws SQLException {
        String sql = "UPDATE pacientes SET cedula = ?, nombres = ?, apellidos = ?, telefono = ?, direccion = ? WHERE Idpaciente = ?";
        
        try (Connection con = ConexionBD.getConexion(); // 🚨 Corregido para usar el import de arriba
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, cedula);
            ps.setString(2, nombres);
            ps.setString(3, apellidos);
            ps.setString(4, telefono);
            ps.setString(5, direccion);
            ps.setInt(6, idPaciente);
            
            return ps.executeUpdate() > 0;
        }
    }

    // 5. MÉTODO OBTENER PACIENTE POR ID 
    public Pacientes obtenerPacientePorId(int id) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE Idpaciente = ?";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pacientes pac = new Pacientes();
                    pac.setIdpaciente(rs.getInt("Idpaciente"));
                    pac.setCedula(rs.getString("cedula"));
                    pac.setNombres(rs.getString("nombres"));
                    pac.setApellidos(rs.getString("apellidos"));
                    pac.setTelefono(rs.getString("telefono"));
                    pac.setDireccion(rs.getString("direccion"));
                    return pac;
                }
            }
        }
        return null;
    }
}