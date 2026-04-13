public class Main {
    public static void main(String[] args) {

        VehiculoDAO dao = new VehiculoDAO();

        dao.insertarVehiculo();
        dao.consultarVehiculos();
        dao.actualizarVehiculo();
        dao.consultarVehiculos();
        dao.eliminarVehiculo();
        dao.consultarVehiculos();
    }
}