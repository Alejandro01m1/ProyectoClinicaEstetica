package Controller;

import Model.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarPerfilEstetico {

    // 1. REGISTRAR UN NUEVO PERFIL
    public boolean agregarPerfil(String motivo, String zona, int edad, String genero, String foto, int idTipoPiel, int idPaciente) throws SQLException {
        String sql = "INSERT INTO perfil_estetico (motivoConsulta, detallesZona, edad, genero, foto, IdtipoPiel, Idpaciente) VALUES (?,?,?,?,?,?,?)";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, motivo);
            ps.setString(2, zona);
            ps.setInt(3, edad);
            ps.setString(4, genero);
            ps.setString(5, foto);
            ps.setInt(6, idTipoPiel);
            ps.setInt(7, idPaciente);
            
            return ps.executeUpdate() > 0;
        }
    }

    // 2. LISTAR TODOS LOS PERFILES 
    public List<PerfilEstetico> listarPerfiles() throws SQLException {
        List<PerfilEstetico> lista = new ArrayList<>();
        String sql = "SELECT pe.*, p.nombres, p.apellidos, tp.nombre AS nombrePiel " +
                     "FROM perfil_estetico pe " +
                     "INNER JOIN pacientes p ON pe.Idpaciente = p.Idpaciente " +
                     "INNER JOIN tipoPiel tp ON pe.IdtipoPiel = tp.IdtipoPiel";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PerfilEstetico pe = new PerfilEstetico();
                pe.setIdPerfil(rs.getInt("IdPerfil"));
                pe.setMotivoConsulta(rs.getString("motivoConsulta"));
                pe.setDetallesZona(rs.getString("detallesZona"));
                pe.setEdad(rs.getInt("edad"));
                pe.setGenero(rs.getString("genero"));
                pe.setFoto(rs.getString("foto"));
                pe.setIdtipoPiel(rs.getInt("IdtipoPiel"));
                pe.setIdpaciente(rs.getInt("Idpaciente"));

                Pacientes pac = new Pacientes();
                pac.setNombres(rs.getString("nombres"));
                pac.setApellidos(rs.getString("apellidos"));
                pe.setPaciente(pac);

                TipoPiel tp = new TipoPiel();
                tp.setNombre(rs.getString("nombrePiel"));
                pe.setTipoPiel(tp);

                lista.add(pe);
            }
        }
        return lista;
    }

    // 3. BUSCAR UN PERFIL POR SU ID
    public PerfilEstetico obtenerPerfilPorId(int id) throws SQLException {
        String sql = "SELECT pe.*, p.nombres, p.apellidos, tp.nombre AS nombrePiel " +
                     "FROM perfil_estetico pe " +
                     "INNER JOIN pacientes p ON pe.Idpaciente = p.Idpaciente " +
                     "INNER JOIN tipoPiel tp ON pe.IdtipoPiel = tp.IdtipoPiel " +
                     "WHERE pe.IdPerfil = ?";
                     
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PerfilEstetico pe = new PerfilEstetico();
                    pe.setIdPerfil(rs.getInt("IdPerfil"));
                    pe.setMotivoConsulta(rs.getString("motivoConsulta"));
                    pe.setDetallesZona(rs.getString("detallesZona"));
                    pe.setEdad(rs.getInt("edad"));
                    pe.setGenero(rs.getString("genero"));
                    pe.setFoto(rs.getString("foto"));
                    pe.setIdtipoPiel(rs.getInt("IdtipoPiel"));
                    pe.setIdpaciente(rs.getInt("Idpaciente"));

                    Pacientes pac = new Pacientes();
                    pac.setNombres(rs.getString("nombres"));
                    pac.setApellidos(rs.getString("apellidos"));
                    pe.setPaciente(pac);

                    TipoPiel tp = new TipoPiel();
                    tp.setNombre(rs.getString("nombrePiel"));
                    pe.setTipoPiel(tp);

                    return pe;
                }
            }
        }
        return null;
    }

    // 4. ELIMINAR UN PERFIL
    public boolean eliminarPerfil(int idPerfil) throws SQLException {
        String sql = "DELETE FROM perfil_estetico WHERE IdPerfil = ?";
        
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idPerfil);
            return ps.executeUpdate() > 0;
        }
    }
}