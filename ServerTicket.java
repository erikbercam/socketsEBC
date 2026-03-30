import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ServerTicket {
    
    private static AtomicInteger contador = new AtomicInteger(1);

    public static void main(String[] args) {
        int puerto = 6060;
        
        ExecutorService pool = Executors.newFixedThreadPool(10);

        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("[SERVER TICKETS] Modo Pool + Atomic iniciado en puerto " + puerto + "...");
            
            while (true) {
                
                Socket s = server.accept();
                System.out.println("[INFO] Cliente conectado. Asignando al pool de hilos.");
                
                
                pool.execute(new GenerarTicket(s));
            }
        } catch (IOException e) { 
            e.printStackTrace(); 
        } finally {
            pool.shutdown(); 
        }
    }

    static class GenerarTicket implements Runnable {
        private Socket s;
        
        public GenerarTicket(Socket s) { this.s = s; }
        
        @Override
        public void run() {

            try (PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
               
                int miTicket = contador.getAndIncrement();

                out.println("SISTEMA PROFESIONAL: GENERANDO SU TICKET...");
                
                Thread.sleep(10000); 
                
                out.println("SU NÚMERO DE TURNO ES EL #" + miTicket);
                System.out.println("[LOG] Ticket #" + miTicket + " entregado exitosamente.");
                
            } catch (Exception e) { 
                System.out.println("Error en la gestión del cliente: " + e.getMessage());
            } finally {
                try {
                    if (s != null && !s.isClosed()) s.close(); 
                } catch (IOException e) { e.printStackTrace(); }
            }
        }
    }
}