import java.io.*;
import java.net.*;

public class ServerTicketBloqueante {
    
    private static int contador = 1;

    public static void main(String[] args) {
        
        try (ServerSocket server = new ServerSocket(6060)) {
            System.out.println("[SERVER TICKETS BLOQUEANTE] Iniciado en puerto 6060...");
            System.out.println("Este servidor solo atiende a un cliente a la vez.");
            
            while (true) {
                
                Socket s = server.accept(); 
                System.out.println("[INFO] Cliente conectado. Procesando...");
                atenderCliente(s);
            }
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }

    private static void atenderCliente(Socket s) {
        try (PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
           
            int miTicket = contador++; 

            out.println("SISTEMA BLOQUEANTE: Generando su ticket...");
            
            Thread.sleep(10000); 
            
            out.println("SU NÚMERO DE TURNO ES EL #" + miTicket);
            System.out.println("[LOG] Ticket #" + miTicket + " entregado. Servidor libre.");
            
            s.close();
        } catch (Exception e) { 
            System.out.println("Error atendiendo al cliente.");
        }
    }
}