import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientChat {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5050);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Introduce tu nombre para el chat: ");
            String nombre = sc.nextLine();
            out.println(nombre); 

            System.out.println("--- BIENVENIDO " + nombre.toUpperCase() + " ---");

       
            Thread escuchar = new Thread(() -> {
                try {
                    String r;
                    while ((r = in.readLine()) != null) {
                        
                        System.out.print("\r" + r + "\n" + "Tú: "); 
                    }
                } catch (IOException e) { System.out.println("\nDesconectado."); }
            });
            escuchar.setDaemon(true);
            escuchar.start();

            while (true) {
                System.out.print("Tú: ");
                if (sc.hasNextLine()) {
                    String m = sc.nextLine();
                    if (m.equalsIgnoreCase("salir")) {
                        out.println("salir"); 
                        break;
                    }
                    out.println(m);
                }
            }
        } catch (IOException e) { System.err.println("Error de conexión."); }
    }
}