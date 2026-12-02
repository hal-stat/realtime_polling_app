import java.io.*;
import java.net.*;
import java.util.*;

public class Server{
  public static void main(String[] args) throws IOException {
    int port = 5050;
    System.out.println("Server başlatılıyor");

    try(ServerSocket serverSocket = new ServerSocket(port)){
      System.out.println("Dinliyorum");
      Socket socketOnay = serverSocket.accept(); 
      System.out.println("bir client bağlandı ");
      BufferedReader okuyucu = new BufferedReader(new InputStreamReader(socketOnay.getInputStream()));
      PrintWriter yazici = new PrintWriter(
        new BufferedWriter(new OutputStreamWriter(socketOnay.getOutputStream())),true
      );
    
      String messagetoClient;
      while ((messagetoClient = okuyucu.readLine()) != null){
          System.out.println("gelen mesaj:"+messagetoClient);
          yazici.println("Server aldı mesajı");

        }

      System.out.println("client ayrıldı");


    }
    
  }
}