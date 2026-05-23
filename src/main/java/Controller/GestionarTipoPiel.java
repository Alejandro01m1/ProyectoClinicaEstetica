package Controller;

import Model.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionarTipoPiel {

    public boolean agregarTipoPiel(String nombre) throws SQLException {
        boolean agregado = false;
        String sql = "INSERT INTO tipoPiel (nombre) VALUES (?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            agregado = ps.executeUpdate() > 0;
        }
        return agregado;
    }

    public List<TipoPiel> listarTiposPiel() throws SQLException {
        List<TipoPiel> lista = new ArrayList<>();
        String sql = "SELECT * FROM tipoPiel";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoPiel tp = new TipoPiel();
                tp.setIdtipoPiel(rs.getInt("IdtipoPiel"));
                tp.setNombre(rs.getString("nombre"));
                lista.add(tp);
            }
        }
        return lista;
    }

    public boolean modificarTipoPiel(int idtipoPiel, String nombre) throws SQLException {
        boolean actualizado = false;
        String sql = "UPDATE tipoPiel SET nombre=? WHERE IdtipoPiel=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setInt(2, idtipoPiel);

            actualizado = ps.executeUpdate() > 0;
        }
        return actualizado;
    }

    public boolean eliminarTipoPiel(int idtipoPiel) throws SQLException {
        String sql = "DELETE FROM tipoPiel WHERE IdtipoPiel = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idtipoPiel);
            return ps.executeUpdate() > 0;
        }
    }
}