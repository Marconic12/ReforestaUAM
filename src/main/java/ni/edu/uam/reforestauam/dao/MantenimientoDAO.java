package ni.edu.uam.reforestauam.dao;

import ni.edu.uam.reforestauam.config.ConexionBD;
import ni.edu.uam.reforestauam.model.Mantenimiento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoDAO {

    public List<Mantenimiento> listarPorArbol(int idArbol) throws SQLException {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimientos WHERE id_arbol = ? ORDER BY fecha DESC, id_mantenimiento DESC";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idArbol);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mantenimiento m = new Mantenimiento();
                    m.setIdMantenimiento(rs.getInt("id_mantenimiento"));
                    m.setIdArbol(rs.getInt("id_arbol"));
                    m.setFecha(rs.getDate("fecha").toLocalDate());
                    m.setTipoActividad(rs.getString("tipo_actividad"));
                    m.setAlturaCm(rs.getDouble("altura_cm"));
                    m.setObservaciones(rs.getString("observaciones"));
                    m.setResponsable(rs.getString("responsable"));
                    lista.add(m);
                }
            }
        }
        return lista;
    }

    public void insertar(Mantenimiento m) throws SQLException {
        String sql = "INSERT INTO mantenimientos (id_arbol, fecha, tipo_actividad, altura_cm, observaciones, responsable) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getIdArbol());
            ps.setDate(2, Date.valueOf(m.getFecha()));
            ps.setString(3, m.getTipoActividad());
            ps.setDouble(4, m.getAlturaCm());
            ps.setString(5, m.getObservaciones());
            ps.setString(6, m.getResponsable());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idMantenimiento) throws SQLException {
        String sql = "DELETE FROM mantenimientos WHERE id_mantenimiento = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMantenimiento);
            ps.executeUpdate();
        }
    }
}