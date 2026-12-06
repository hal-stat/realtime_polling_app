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

      Poll anket = new Poll("En sevdiğim dil hangisi?",new String[]{"java","python","C"});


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
                if(messagetoClient.startsWith("/")){
                  String[] parcalar = messagetoClient.split(" ");

                  switch(parcalar[0]){
                    case "/oy":
                      if(parcalar.length <2){
                        yazici.println("Kullanım: /oy <numara>");
                        break;
                      }
                      try{
                      int secim = Integer.parseInt(parcalar[1]);
                      yazici.println(anket.oyVer(adi, secim));
                    }
                      catch(NumberFormatException e){
                        yazici.println("lütfen bir sayi girin. Örnek: /oy 2");
                      }
                      break;
                    case "/sonuc":
                      yazici.println(anket.sonuclar());
                      break;
                    case "/yardim":
                      yazici.println("komutlar: /oy <numara>, /sonuc, /yardim");
                      break;
                    default:
                      yazici.println("bilinmeyen komut. /yardim yazın");
                  }
                }
                else{
                  for(PrintWriter w: clientler){
                  w.println("["+adi+"]"+":"+messagetoClient);
                }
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