import java.io.*;
import java.net.*;
import java.util.*;

public class Server{
  public static void main(String[] args) throws IOException {
    int port = 5050;
    System.out.println("Server başlatılıyor");

    try(ServerSocket serverSocket = new ServerSocket(port)){
      while(true){
          System.out.println("Dinliyorum");
          Socket socketOnay = serverSocket.accept();

          Thread client = new Thread(() ->{
            try(Socket s = socketOnay){
              BufferedReader okuyucu = new BufferedReader(new InputStreamReader(socketOnay.getInputStream()));
              PrintWriter yazici = new PrintWriter(
                new BufferedWriter(new OutputStreamWriter(socketOnay.getOutputStream())),true);
              String messagetoClient;
              yazici.println("kullanici adini giriniz");
              String adi = okuyucu.readLine();
              System.out.println(adi+ " bağlandı.");
              while ((messagetoClient = okuyucu.readLine()) != null){
              System.out.println(adi+": "+messagetoClient);
              yazici.println("Server aldı mesajı");
              }
              System.out.println(adi+" ayrıldı");
            }
            catch(IOException e){
              System.out.println("");
            }
          });
          client.start();
          }
    }
    
  }
}