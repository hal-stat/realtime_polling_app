import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Server{
  public static void main(String[] args) throws IOException {
    int port = 5050;
    System.out.println("Server başlatılıyor");

    try(ServerSocket serverSocket = new ServerSocket(port)){
      
      List<PrintWriter> clientler = new CopyOnWriteArrayList<>();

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
              clientler.add(yazici);
              System.out.println(adi+ " bağlandı.");
              for(PrintWriter w: clientler){
                w.println(adi+" sohbete katıldı.");
              }
              while ((messagetoClient = okuyucu.readLine()) != null){
                for(PrintWriter w: clientler){
                  w.println("["+adi+"]"+":"+messagetoClient);
                }
              }
              clientler.remove(yazici);
              for(PrintWriter w:clientler){
                w.println("["+adi+"]"+":"+"ayrildi");
              }
            }
            catch(IOException e){
              System.out.println("Bağlantı hatası:"+e.getMessage());
            }
          });
          client.start();
          }
    }
    
  }
}