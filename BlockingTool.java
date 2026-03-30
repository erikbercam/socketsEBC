import java.net.Socket;

public class BlockingTool {
    public static void main(String[] args) {
        try {
            System.out.println("Conectando para bloquear el servidor...");
            Socket s = new Socket("localhost", 6060);
            System.out.println("CONECTADO. El servidor ahora está bloqueado.");
            Thread.sleep(60000); // Se queda conectado 1 minuto sin hacer nada
        } catch (Exception e) { e.printStackTrace(); }
    }
}