import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerMultithreads {
    public static void main(String[] args) throws IOException {
        int nb=0;
        InetAddress localIp = InetAddress.getLocalHost();
        InetSocketAddress socketAddress = new InetSocketAddress(localIp, 1234);
        ServerSocket ss = new ServerSocket();
        System.out.println("le serveur en attente la connection de client");
        while (true) {
            nb=nb+1;
            Socket client=ss.accept();
            System.out.println("le client numéro "+nb +" est connecté ");
            ClientProcess clientp=new ClientProcess(client,nb);
            clientp.start();
        }
    }
}
