import java.io.*;
import java.net.*;

public class ClienteStress {
    public static void main(String[] args) {
        int puerto = 8081; 
        int numPeticiones = 50;

        for (int i = 0; i < numPeticiones; i++) {
            final int id = i;
            new Thread(() -> {
                try (Socket s = new Socket("localhost", puerto);
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                    
                    out.println("Peticion " + id);
                    System.out.println("Respuesta " + id + ": " + in.readLine());
                } catch (IOException e) { System.err.println("Error en peticion " + id); }
            }).start();
        }
    }
}