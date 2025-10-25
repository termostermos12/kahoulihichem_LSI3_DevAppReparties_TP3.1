import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;

public class CP extends Thread {
   private Socket s;

   public CP(Socket var1) {
      this.s = var1;
   }

   public void Start() throws IOException {
      System.out.println("Je suis un client pas encore connecté…");
      InetAddress serverIP = InetAddress.getLocalHost();
      Socket client=new Socket(serverIP,1234);
      InputStream var1 = this.s.getInputStream();
      System.out.println("le client est connecté ");
      OutputStream var2 = this.s.getOutputStream();
      this.s.close();
      throw new UnsupportedOperationException("Unimplemented method 'Start'");
   }
}

