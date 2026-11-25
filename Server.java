import java.io.*;
import java.net.*;

public class Server{
  public static void main(String[] args) throws IOException {
    int port = 5050;
    System.out.println("Server başlatılıyor");

    try(ServerSocket serverSocket = new ServerSocket(port)){
      System.out.println("Dinliyorum");
      Socket socketOnay = serverSocket.accept(); 
      System.out.println("bir client bağlandı ");
      BufferedReader okuyucu = new BufferedReader(new InputStreamReader(socketOnay.getInputStream()));

      String messageClient;
      while ((messageClient = okuyucu.readLine()) != null){
          System.out.println("gelen mesaj:"+messageClient);
        }

      System.out.println("client ayrıldı");


    }
    
  }
}