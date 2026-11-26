package ni.edu.uam.reforestauam.dao;

import ni.edu.uam.reforestauam.config.ConexionBD;
import ni.edu.uam.reforestauam.model.Arbol;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ArbolDAO {

    public List<Arbol> listarTodos() throws SQLException {
        List<Arbol> lista = new ArrayList<>();
        String sql = """
                SELECT a.id_arbol, a.codigo, a.id_especie, e.nombre_comun,
                       a.ubicacion, a.fecha_siembra, a.estado, a.responsable, a.ruta_foto
                FROM arboles a
                INNER JOIN especies e ON a.id_especie = e.id_especie
                ORDER BY a.id_arbol DESC
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Arbol a = new Arbol();
                a.setIdArbol(rs.getInt("id_arbol"));
                a.setCodigo(rs.getString("codigo"));
                a.setIdEspecie(rs.getInt("id_especie"));
                a.setNombreEspecie(rs.getString("nombre_comun"));
                a.setUbicacion(rs.getString("ubicacion"));
                Date fecha = rs.getDate("fecha_siembra");
                if (fecha != null) {
                    a.setFechaSiembra(fecha.toLocalDate());
                }
                a.setEstado(rs.getString("estado"));
                a.setResponsable(rs.getString("responsable"));
                a.setRutaFoto(rs.getString("ruta_foto"));
                lista.add(a);
            }
        }
        return lista;
    }

    public void insertar(Arbol a) throws SQLException {
        String sql = """
                INSERT INTO arboles (codigo, id_especie, ubicacion, fecha_siembra, estado, responsable, ruta_foto)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getCodigo());
            ps.setInt(2, a.getIdEspecie());
            ps.setString(3, a.getUbicacion());
            ps.setDate(4, Date.valueOf(a.getFechaSiembra()));
            ps.setString(5, a.getEstado());
            ps.setString(6, a.getResponsable());
            ps.setString(7, a.getRutaFoto());
            ps.executeUpdate();
        }
    }

    public void actualizar(Arbol a) throws SQLException {
        String sql = """
                UPDATE arboles
                SET codigo = ?, id_especie = ?, ubicacion = ?, fecha_siembra = ?,
                    estado = ?, responsable = ?, ruta_foto = ?
                WHERE id_arbol = ?
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getCodigo());
            ps.setInt(2, a.getIdEspecie());
            ps.setString(3, a.getUbicacion());
            ps.setDate(4, Date.valueOf(a.getFechaSiembra()));
            ps.setString(5, a.getEstado());
            ps.setString(6, a.getResponsable());
            ps.setString(7, a.getRutaFoto());
            ps.setInt(8, a.getIdArbol());
            ps.executeUpdate();
        }
    }

    public void actualizarEstado(int idArbol, String nuevoEstado) throws SQLException {
        String sql = "UPDATE arboles SET estado = ? WHERE id_arbol = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idArbol);
            ps.executeUpdate();
        }
    }

    public void eliminar(int idArbol) throws SQLException {
        String sql = "DELETE FROM arboles WHERE id_arbol = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idArbol);
            ps.executeUpdate();
        }
    }

    public Map<String, Double> obtenerEstadisticasAmbientales() throws SQLException {
        Map<String, Double> stats = new HashMap<>();
        String sql = """
                SELECT COUNT(a.id_arbol) AS total,
                       COALESCE(SUM(e.co2_anual_kg), 0) AS co2,
                       COALESCE(SUM(e.o2_anual_kg), 0) AS o2,
                       COUNT(*) FILTER (WHERE a.estado = 'Saludable') AS saludables
                FROM arboles a
                INNER JOIN especies e ON a.id_especie = e.id_especie
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                stats.put("total", rs.getDouble("total"));
                stats.put("co2", rs.getDouble("co2"));
                stats.put("o2", rs.getDouble("o2"));
                stats.put("saludables", rs.getDouble("saludables"));
            }
        }
        return stats;
    }

    public Map<String, Integer> contarPorEspecie() throws SQLException {
        Map<String, Integer> datos = new LinkedHashMap<>();
        String sql = """
                SELECT e.nombre_comun, COUNT(a.id_arbol) AS cantidad
                FROM arboles a
                INNER JOIN especies e ON a.id_especie = e.id_especie
                GROUP BY e.nombre_comun
                ORDER BY cantidad DESC
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.put(rs.getString("nombre_comun"), rs.getInt("cantidad"));
            }
        }
        return datos;
    }

    public Map<String, Integer> contarPorEstado() throws SQLException {
        Map<String, Integer> datos = new LinkedHashMap<>();
        String sql = """
                SELECT estado, COUNT(id_arbol) AS cantidad
                FROM arboles
                GROUP BY estado
                ORDER BY cantidad DESC
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.put(rs.getString("estado"), rs.getInt("cantidad"));
            }
        }
        return datos;
    }
}