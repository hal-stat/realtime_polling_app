# Real-time Polling App

Java ile socket tabanlı, terminalde çalışan bir anket ve sohbet uygulaması. Bir server'a birden fazla client bağlanabilir. Kullanıcılar birbirleriyle anlık mesajlaşabilir ve ortak bir ankete oy verebilir.

Bu proje, socket'ler, thread'ler ve paylaşılan durum (state) yönetimini öğrenmek için sıfırdan yazılmış bir öğrenme projesidir.

## Özellikler

- **Çoklu client:** Server her bağlanan client için ayrı bir thread açar, aynı anda birden fazla kullanıcıya hizmet verir.
- **Kullanıcı adı:** Bağlanan her kullanıcıdan bir ad istenir, mesajlar bu adla gösterilir.
- **Anlık sohbet (broadcast):** Bir kullanıcının yazdığı mesaj bağlı olan herkese iletilir.
- **Anket:** Her kullanıcı ankete bir kez oy verebilir. Oylar server'da tutulur.
- **Event-driven client:** Client, server'dan gelen mesajları arka planda ayrı bir thread ile dinler. Kullanıcı yazarken gelen mesajlar anında ekrana düşer.
- **Thread güvenliği:** Bağlı client listesi `CopyOnWriteArrayList` ile, oy sayımı `synchronized` metotlarla korunur.

## Gereksinimler

- Java JDK 11 veya üstü

## Çalıştırma

Derle:

```bash
javac *.java
```

Server'ı başlat:

```bash
java Server
```

Ayrı terminallerde istediğin kadar client aç:

```bash
java Client
```

Client açılınca önce kullanıcı adını gir, sonra mesaj yazmaya ya da komut kullanmaya başlayabilirsin.

Server `127.0.0.1` adresinde, `5050` portunda çalışır. Server'ı durdurmak için `Control + C`.

## Komutlar

| Komut | Açıklama |
|---|---|
| `/oy <numara>` | Belirtilen seçeneğe oy verir. Örnek: `/oy 1` |
| `/sonuc` | Güncel anket sonuçlarını gösterir |
| `/yardim` | Komut listesini gösterir |
| `çıkış` | Client'tan çıkar |

`/` ile başlamayan her satır sohbet mesajı olarak herkese gönderilir.

Anket sorusu: **En sevdiğim dil hangisi?** Seçenekler: `1) java`, `2) python`, `3) C`

## Proje yapısı

| Dosya | Görevi |
|---|---|
| `Server.java` | Bağlantıları kabul eder, her client için bir thread açar, komutları işler ve mesajları herkese iletir. |
| `Client.java` | Server'a bağlanır. Ana thread klavyeden okuyup gönderir, dinleyici thread gelen mesajları ekrana yazar. |
| `Poll.java` | Anketin sorusunu, seçeneklerini ve oylarını tutar. Oy verme kurallarını (geçerli numara, kişi başı tek oy) uygular. |

## Öğrendiklerim

- `ServerSocket` ve `Socket` ile TCP bağlantısı kurmak
- `InputStream` / `OutputStream` katmanları: `BufferedReader`, `InputStreamReader`, `PrintWriter`
- Checked ve unchecked exception farkı
- Blocking çağrılar (`accept`, `readLine`, `nextLine`) ve neden thread'e ihtiyaç duyulduğu
- Thread ve lambda ile eş zamanlı çalışma
- Race condition ve `synchronized`, thread-safe koleksiyonlar
- Basit bir metin protokolü tasarlamak (komutlar ve mesajlar)
