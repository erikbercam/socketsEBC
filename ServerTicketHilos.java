import java.io.*;
import java.net.*;

public class ServerTicketHilos {
    
    private static int contador = 1;

    public static void main(String[] args) {
        int puerto = 6060;
        
        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("[SERVER TICKETS] Solución 2: Hilos manuales iniciado en puerto " + puerto + "...");
            
            while (true) {
                Socket s = server.accept();
                System.out.println("[INFO] Cliente conectado. Creando nuevo hilo dedicado...");
                
                new Thread(new GenerarTicket(s)).start();
            }
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    static class GenerarTicket implements Runnable {
        private Socket s;
        
        public GenerarTicket(Socket s) { this.s = s; }
        
        @Override
        public void run() {
            try (PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
              
                int miTicket = contador++; 

                out.println("SISTEMA CONCURRENTE (Hilos): Generando su ticket...");
                
               
                Thread.sleep(10000); 
                
                out.println("SU NÚMERO DE TURNO ES EL #" + miTicket);
                System.out.println("[LOG] Ticket #" + miTicket + " entregado por el hilo: " + Thread.currentThread().getName());
                
            } catch (Exception e) { 
                System.out.println("Error en el hilo: " + e.getMessage());
            } finally {
                try {
                    if (s != null && !s.isClosed()) s.close(); 
                } catch (IOException e) { e.printStackTrace(); }
            }
        }
    }
}