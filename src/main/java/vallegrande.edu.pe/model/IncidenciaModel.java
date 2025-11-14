package vallegrande.edu.pe.model;

import vallegrande.edu.pe.database.ConexionBD;

import java.sql.*;
import java.util.ArrayList;

public class IncidenciaModel {

    private Connection connection;

    public IncidenciaModel() {
        connection = ConexionBD.conectar();
    }

    // INSERT
    public void registrar(Incidencia inc) {
        String sql = "INSERT INTO incidencia (tipo, aula, fecha, estado, descripcion) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, inc.getTipo());
            stmt.setString(2, inc.getAula());
            stmt.setDate(3, inc.getFecha());
            stmt.setString(4, inc.getEstado());
            stmt.setString(5, inc.getDescripcion());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public ArrayList<Incidencia> listar() {
        ArrayList<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencia";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getDate("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }

        return lista;
    }

    // UPDATE
    public void modificar(Incidencia inc) {
        String sql = "UPDATE incidencia SET tipo=?, aula=?, fecha=?, estado=?, descripcion=? WHERE id=?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, inc.getTipo());
            stmt.setString(2, inc.getAula());
            stmt.setDate(3, inc.getFecha());
            stmt.setString(4, inc.getEstado());
            stmt.setString(5, inc.getDescripcion());
            stmt.setInt(6, inc.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // DELETE
    public void eliminar(int id) {
        String sql = "DELETE FROM incidencia WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // BUSCAR
    public ArrayList<Incidencia> buscar(String filtro) {
        ArrayList<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencia WHERE tipo LIKE ? OR aula LIKE ? OR estado LIKE ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + filtro + "%");
            stmt.setString(2, "%" + filtro + "%");
            stmt.setString(3, "%" + filtro + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getDate("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }

        return lista;
    }
}
