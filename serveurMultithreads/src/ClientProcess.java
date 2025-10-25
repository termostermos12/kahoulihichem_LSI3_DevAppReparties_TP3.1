import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientProcess extends Thread {
    Socket s;
    int nb;
    
    public ClientProcess(Socket client, int num) {
        s = client;
        nb = num;
    }
    
    public void run() {
        try  {
            System.out.println("Je suis un client pas encore connecté…");
            Socket client=new Socket("localhost",1234);
            System.out.println("le client est connecté ");
            s.close();
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
