import java.io.*;
import java.net.*;
import java.nio.*;
import java.nio.channels.*;
import java.util.*;

public class SimuNginx {
    public static void main(String[] args) throws IOException {
        
        Selector selector = Selector.open(); 
        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.bind(new InetSocketAddress(8082));
        serverChannel.configureBlocking(false); 
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);

        System.out.println("SIMULADOR NGINX: Escuchando en puerto 8082 (Event Loop)");

        while (true) {
           
            selector.select(); 
            Set<SelectionKey> keys = selector.selectedKeys();
            Iterator<SelectionKey> iter = keys.iterator();

            while (iter.hasNext()) {
                SelectionKey key = iter.next();
                if (key.isAcceptable()) {
                    registerClient(serverChannel, selector);
                } else if (key.isReadable()) {
                    answerClient(key);
                }
                iter.remove();
            }
        }
    }

    private static void registerClient(ServerSocketChannel server, Selector selector) throws IOException {
        SocketChannel client = server.accept();
        client.configureBlocking(false);
        client.register(selector, SelectionKey.OP_READ);
    }

    private static void answerClient(SelectionKey key) throws IOException {
        SocketChannel client = (SocketChannel) key.channel();
        ByteBuffer buffer = ByteBuffer.allocate(256);
        client.read(buffer); 
        client.write(ByteBuffer.wrap("HTTP/1.1 200 OK\n\nRespuesta Nginx".getBytes()));
        client.close();
    }
}