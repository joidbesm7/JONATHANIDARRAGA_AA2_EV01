import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehiculoDAO {

    public void insertarVehiculo() {
        String sql = "INSERT INTO vehiculo (placa, marca, modelo, color, tipo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "ZZZ999");
            stmt.setString(2, "Toyota");
            stmt.setString(3, "Corolla");
            stmt.setString(4, "Blanco");
            stmt.setString(5, "Carro");

            stmt.executeUpdate();
            System.out.println("Vehículo insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar");
            e.printStackTrace();
        }
    }

    public void consultarVehiculos() {
        String sql = "SELECT * FROM vehiculo";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Placa: " + rs.getString("placa"));
                System.out.println("Marca: " + rs.getString("marca"));
                System.out.println("Modelo: " + rs.getString("modelo"));
                System.out.println("Color: " + rs.getString("color"));
                System.out.println("Tipo: " + rs.getString("tipo"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar");
            e.printStackTrace();
        }
    }

    public void actualizarVehiculo() {
        String sql = "UPDATE vehiculo SET color = ? WHERE placa = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "Azul");
            stmt.setString(2, "ZZZ999");

            stmt.executeUpdate();
            System.out.println("Vehículo actualizado");

        } catch (SQLException e) {
            System.out.println("Error al actualizar");
            e.printStackTrace();
        }
    }

    public void eliminarVehiculo() {
        String sql = "DELETE FROM vehiculo WHERE placa = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "ZZZ999");

            stmt.executeUpdate();
            System.out.println("Vehículo eliminado");

        } catch (SQLException e) {
            System.out.println("Error al eliminar");
            e.printStackTrace();
        }
    }
}