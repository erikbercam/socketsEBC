import java.io.*;
import java.net.*;

public class ClientTicket {
    public static void main(String[] args) {
        try (Socket s = new Socket("localhost", 6060);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
            System.out.println("Solicitando ticket al servidor...");
            System.out.println("RESPUESTA RECIBIDA: " + in.readLine());
        } catch (IOException e) { System.err.println("Servidor de tickets no disponible."); }
    }
}