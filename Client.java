import java.io.*;
import java.net.*;


public class Client {
  public static void main(String[] args) throws IOException{
    String host = "127.0.0.1";
    int port = 5050;

    try(Socket clientSocket = new Socket(host,port)){
      System.out.println("Servere bağlandım");

      BufferedReader okuyucu = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

      PrintWriter yazici = new PrintWriter(
        new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream())),true);
    
    yazici.println("merhaba server");

    String messagefromServer;
    messagefromServer = okuyucu.readLine();
    System.out.println("serverdan gelen mesaj:"+messagefromServer);

    System.out.println("bağlantı koptu");


    }
  }
}
