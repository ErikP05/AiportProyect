import Infrastructure.Ports.RFIDPorts;
import Infrastructure.Ports.SerialRFIDPorts;

public class App {


public static void main(String[] args) {
RFIDPorts rfid = new SerialRFIDPorts();
System.out.println("Iniciando lector RFID...");
rfid.connect();

while (true) {
String uid = rfid.readUID();


if (uid != null) {
System.out.println(" Tarjeta detectada: " + uid);
}
}
}
}