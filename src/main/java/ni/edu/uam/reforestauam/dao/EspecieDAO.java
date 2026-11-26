package ni.edu.uam.reforestauam.dao;

import ni.edu.uam.reforestauam.config.ConexionBD;
import ni.edu.uam.reforestauam.model.Especie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EspecieDAO {

    public List<Especie> listarTodas() throws SQLException {
        List<Especie> lista = new ArrayList<>();
        String sql = "SELECT * FROM especies ORDER BY nombre_comun";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Especie e = new Especie();
                e.setIdEspecie(rs.getInt("id_especie"));
                e.setNombreComun(rs.getString("nombre_comun"));
                e.setNombreCientifico(rs.getString("nombre_cientifico"));
                e.setCo2AnualKg(rs.getDouble("co2_anual_kg"));
                e.setO2AnualKg(rs.getDouble("o2_anual_kg"));
                e.setRecomendacionesCuidado(rs.getString("cuidados"));
                e.setBeneficios(rs.getString("beneficios"));
                lista.add(e);
            }
        }
        return lista;
    }

    public void insertar(Especie e) throws SQLException {
        String sql = """
                INSERT INTO especies (nombre_comun, nombre_cientifico, co2_anual_kg, o2_anual_kg, cuidados, beneficios)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNombreComun());
            ps.setString(2, e.getNombreCientifico());
            ps.setDouble(3, e.getCo2AnualKg());
            ps.setDouble(4, e.getO2AnualKg());
            ps.setString(5, e.getRecomendacionesCuidado());
            ps.setString(6, e.getBeneficios());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idEspecie) throws SQLException {
        String sql = "DELETE FROM especies WHERE id_especie = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEspecie);
            ps.executeUpdate();
        }
    }
}