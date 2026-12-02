import java.io.*;
import java.net.*;
import java.util.*;


public class Client {
  public static void main(String[] args) throws IOException{
    String host = "127.0.0.1";
    int port = 5050;

    try(Socket clientSocket = new Socket(host,port)){
      System.out.println("Servere bağlandım");

      BufferedReader okuyucu = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

      PrintWriter yazici = new PrintWriter(
        new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream())),true);
    
    Thread dinleyici = new Thread(() -> {
      try{
        String messagefromServer;
        while((messagefromServer =okuyucu
          .readLine()) != null){
          System.out.println("serverdan gelen mesaj"+messagefromServer);
        }
      }
      catch(IOException e){
        System.out.println("Bağlantı kesildi:"+e.getMessage());
      }
      
    });
    dinleyici.start();
    Scanner kullanıcı_input = new Scanner(System.in);
    String girdi;
    while(true){
      girdi=kullanıcı_input.nextLine();
      if (girdi.equals("çıkış")){
        System.out.println("çıkış yapılıyor");
        break;
      }
      else{
        yazici.println(girdi );
      }
    }


    
    System.out.println("bağlantı koptu");


    }
  }
}
