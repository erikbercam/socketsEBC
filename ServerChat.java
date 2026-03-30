import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ServerChat {
    private static Map<PrintWriter, String> clientes = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        int puerto = 5050;
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("[SERVIDOR CHAT] Iniciado en puerto " + puerto);

            while (true) {
                Socket socket = servidor.accept();
                new Thread(new ManejadorChat(socket)).start();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void broadcast(String mensaje, PrintWriter emisor) {
        for (PrintWriter out : clientes.keySet()) {
            if (out != emisor) {
                out.println(mensaje);
            }
        }
    }

    static class ManejadorChat implements Runnable {
        private Socket socket;
        private PrintWriter out;

        public ManejadorChat(Socket socket) { this.socket = socket; }

        @Override
        public void run() {
            try {
                out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                
                String nombre = in.readLine();
                clientes.put(out, nombre);
                
                System.out.println("[CONEXIÓN] " + nombre + " se ha unido desde " + socket.getInetAddress());
                broadcast(">>> " + nombre + " ha entrado al chat", out);

                String msg;
                while ((msg = in.readLine()) != null) {
                    if (msg.equalsIgnoreCase("salir")) break;
                    System.out.println("[" + nombre + "]: " + msg);
                    broadcast(nombre + ": " + msg, out);
                }
            } catch (IOException e) {
                System.out.println("Conexión perdida.");
            } finally {
                if (out != null) {
                    String nombre = clientes.remove(out);
                    broadcast("<<< " + nombre + " ha salido del chat", out);
                }
                try { socket.close(); } catch (IOException e) { e.printStackTrace(); }
            }
        }
    }
}