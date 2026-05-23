package dao;

import modelo.Asistente;
import modelo.Evento;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EventoDAO {
    private Connection conexion;

    public EventoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void insertarEvento(Evento e) {
        String sql = "INSERT INTO eventos (nombre, ubicacion, fecha, precio) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, e.getNombre());
            pstmt.setString(2, e.getUbicacion());
            pstmt.setString(3, e.getFecha());
            pstmt.setDouble(4, e.getPrecio());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) e.setId(rs.getInt(1));
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void actualizar(int id, String nombre, String ubicacion, String fecha, double precio) {
        String sql = "UPDATE eventos SET nombre=?, ubicacion=?, fecha=?, precio=? WHERE id=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, ubicacion);
            pstmt.setString(3, fecha);
            pstmt.setDouble(4, precio);
            pstmt.setInt(5, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM eventos WHERE id=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public Map<String, Long> obtenerTodosEventosConNumeroAsistentes() {
        Map<String, Long> resultado = new LinkedHashMap<>();
        String sql = "SELECT e.nombre, COUNT(i.asistente_id) as total " +
                "FROM eventos e LEFT JOIN inscripciones i ON e.id = i.evento_id " +
                "GROUP BY e.id, e.nombre";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                resultado.put(rs.getString("nombre"), rs.getLong("total"));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return resultado;
    }

    public List<Asistente> obtenerAsistentesPorEvento(int idEvento) {
        List<Asistente> lista = new ArrayList<>();
        String sql = "SELECT a.* FROM asistentes a " +
                "JOIN inscripciones i ON a.id = i.asistente_id WHERE i.evento_id = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idEvento);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(new Asistente(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("email"), rs.getInt("edad")));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }

    public List<Evento> obtenerEventosConMasDe2Asistentes() {
        List<Evento> lista = new ArrayList<>();
        String sql = "SELECT e.* FROM eventos e JOIN inscripciones i ON e.id = i.evento_id " +
                "GROUP BY e.id HAVING COUNT(i.asistente_id) > 2";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapEvento(rs));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }

    public List<Evento> obtenerTop3EventosIngresos() {
        List<Evento> lista = new ArrayList<>();
        String sql = "SELECT e.* FROM eventos e JOIN inscripciones i ON e.id = i.evento_id " +
                "GROUP BY e.id ORDER BY (COUNT(i.asistente_id) * e.precio) DESC LIMIT 3";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapEvento(rs));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }

    // Evento más caro de una ubicación dada
    public Evento obtenerEventoMasCaroPorUbicacion(String ubicacion) {
        String sql = "SELECT * FROM eventos WHERE ubicacion = ? ORDER BY precio DESC LIMIT 1";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, ubicacion);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return mapEvento(rs);
        } catch (SQLException ex) { ex.printStackTrace(); }
        return null;
    }

    private Evento mapEvento(ResultSet rs) throws SQLException {
        return new Evento(rs.getInt("id"), rs.getString("nombre"),
                rs.getString("ubicacion"), rs.getString("fecha"), rs.getDouble("precio"));
    }
}