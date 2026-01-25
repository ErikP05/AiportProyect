import BusinessLogic.FactoryBL;
import BusinessLogic.Entities.Pasajeroimp;
import BusinessLogic.Interfaces.IPasajeroService;
import BusinessLogic.Interfaces.ICheckInService;
import Infrastructure.AppException;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("--- Prueba de Business Logic ---");
        try {
            // Probar registro de pasajero
            IPasajeroService pasajeroService = new Pasajeroimp();
            String uniqueRfid = "RFID" + System.currentTimeMillis();
            String uniqueCedula = "CED" + System.currentTimeMillis();
            boolean registrado = pasajeroService.registrarPasajero(
                "Juan", "Pérez", uniqueCedula, "juan@mail.com", uniqueRfid, "1990-01-01", 1);
            System.out.println("Pasajero registrado: " + registrado);

            // Probar check-in (requiere que exista una reserva con id 1 y el UID correspondiente)
            FactoryBL<Object> factory = new FactoryBL<>(null); // null porque no usaremos oDAO aquí
            ICheckInService checkInService = factory.createCheckInService();
            boolean checkin = checkInService.realizarCheckIn(1, uniqueRfid);
            System.out.println("Check-in realizado: " + checkin);
        } catch (AppException e) {
            System.err.println("Error de aplicación: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error general: " + e.getMessage());
        }
    }
}
