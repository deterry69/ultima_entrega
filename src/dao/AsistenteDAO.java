package dao;

import modelo.Asistente;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AsistenteDAO {
    private Connection conexion;

    public AsistenteDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void insertarAsistente(Asistente a) {
        String sql = "INSERT INTO asistentes (nombre, email, edad) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, a.getNombre());
            pstmt.setString(2, a.getEmail());
            pstmt.setInt(3, a.getEdad());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) a.setId(rs.getInt(1));
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void actualizar(int id, String nombre, String email, int edad) {
        String sql = "UPDATE asistentes SET nombre=?, email=?, edad=? WHERE id=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, email);
            pstmt.setInt(3, edad);
            pstmt.setInt(4, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM asistentes WHERE id=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void inscribirEnEvento(int idAsistente, int idEvento, String fecha) {
        String sql = "INSERT INTO inscripciones (asistente_id, evento_id, fecha_inscripcion) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idAsistente);
            pstmt.setInt(2, idEvento);
            pstmt.setString(3, fecha);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void eliminarInscripcion(int idAsistente, int idEvento) {
        String sql = "DELETE FROM inscripciones WHERE asistente_id=? AND evento_id=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idAsistente);
            pstmt.setInt(2, idEvento);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public Map<String, Double> obtenerTodosAsistentesConGastoTotal() {
        Map<String, Double> resultado = new LinkedHashMap<>();
        String sql = "SELECT a.nombre, COALESCE(SUM(e.precio), 0) as gasto_total " +
                "FROM asistentes a LEFT JOIN inscripciones i ON a.id = i.asistente_id " +
                "LEFT JOIN eventos e ON i.evento_id = e.id " +
                "GROUP BY a.id, a.nombre";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                resultado.put(rs.getString("nombre"), rs.getDouble("gasto_total"));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return resultado;
    }

    public double obtenerEdadMedia() {
        String sql = "SELECT AVG(edad) FROM asistentes";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException ex) { ex.printStackTrace(); }
        return 0;
    }

    public List<Asistente> obtenerAsistentesSinInscripcion() {
        List<Asistente> lista = new ArrayList<>();
        String sql = "SELECT * FROM asistentes WHERE id NOT IN (SELECT asistente_id FROM inscripciones)";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Asistente(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("email"), rs.getInt("edad")));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }
}