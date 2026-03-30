import java.io.*;
import java.net.*;

public class SimuApache {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(8081);
        System.out.println("SIMULADOR APACHE: Escuchando en puerto 8081 (1 hilo por cliente)");

        while (true) {
            Socket cliente = server.accept(); // Acepta la conexión [cite: 183]
            // Apache asigna un hilo dedicado a esta conexión [cite: 190, 193]
            new Thread(() -> {
                try (BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {
                    
                    // Simula I/O bloqueante: el hilo espera datos del cliente [cite: 201, 203]
                    String request = in.readLine(); 
                    Thread.sleep(2000); // Simula procesamiento pesado
                    out.println("HTTP/1.1 200 OK\n\nRespuesta desde Apache Simu");
                    cliente.close();
                } catch (Exception e) { e.printStackTrace(); }
            }).start();
        }
    }
}