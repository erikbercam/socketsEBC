import java.io.*;
import java.net.*;
import java.util.Properties;

public class webServer {
    public static void main(String[] args) {
        Properties config = new Properties();
         
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            config.load(fis);
        } catch (IOException e) {
            System.err.println("No se pudo cargar config.properties, usando valores por defecto.");
        }

        int puerto = Integer.parseInt(config.getProperty("port", "8080"));
        String archivoHTML = config.getProperty("html_file", "index.html");

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor Web iniciado en http://localhost:" + puerto);
            
            while (true) {
                try (Socket cliente = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     OutputStream out = cliente.getOutputStream()) {

                   
                    String line = in.readLine();
                    if (line != null) System.out.println("Petición recibida: " + line);

                
                    File file = new File(archivoHTML);
                    byte[] content = new byte[(int) file.length()];
                    FileInputStream fileIn = new FileInputStream(file);
                    fileIn.read(content);
                    fileIn.close();

                 
                    String header = "HTTP/1.1 200 OK\r\n" +
                                    "Content-Type: text/html\r\n" +
                                    "Content-Length: " + content.length + "\r\n" +
                                    "Connection: close\r\n\r\n";
                    
                    out.write(header.getBytes());
                    out.write(content);
                    out.flush();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}