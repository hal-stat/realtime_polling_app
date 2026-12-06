import java.util.*;

public class Poll {
  private String soru;
  private String[] secenekler;
  private int[] oylar;
  private Set<String> oyVerenler = new HashSet<>();

  public Poll(String soru , String[] secenekler){
    this.soru=soru;
    this.secenekler = secenekler;
    this.oylar = new int[secenekler.length];
  }

  public synchronized String oyVer(String kullanici,int secim){
    if(secim<1 || secim > secenekler.length ){
      return "Geçersiz numara ";
    }

    if(oyVerenler.contains(kullanici)){
      return "Zaten oy verdin";
    }

    oylar[secim - 1]++;

    oyVerenler.add(kullanici);

    return "Oyun alındı "+secenekler[secim - 1];
  }

public synchronized String sonuclar(){
  String secenek =" ";
  for(int i=0; i<oylar.length; i++){
    secenek = secenek + secenekler[i]+": " + oylar[i]   + " |";
  }
  return secenek;
}

}
