# Event Ticket API (Distributed Ticket Flow) 🎫

Bu proje, yüksek trafikli etkinliklerde bilet satış işlemlerini simüle eden ve veri tutarlılığını hedefleyen kurumsal mimaride yazılmış bir **Spring Boot REST API** uygulamasıdır.

### 🚀 Öne Çıkan Özellikler
* **Yüksek Veri Tutarlılığı:** Eşzamanlı (concurrency) bilet alımlarında kapasitenin doğru düşürülmesi ve yarış durumlarının (race conditions) engellenmesi için thread-safe `synchronized` servis mekanizması geliştirilmiştir.
* **Katmanlı Mimari:** Proje; Controller, Service, Model, Repository ve Exception katmanları olarak tamamen Clean Code prensiplerine uygun inşa edilmiştir.
* **H2 In-Memory Database:** Uygulama ayağa kalktığı anda test verilerini hazır hale getiren otomatik `CommandLineRunner` entegrasyonu mevcuttur. Proje her başladığında örnek etkinlik otomatik üretilir.

### 🛠️ Kullanılan Teknolojiler
* **Backend:** Java 17, Spring Boot, Spring Data JPA
* **Veritabanı:** H2 Database Engine (In-Memory)
* **Derleme Aracı:** Maven

### 📲 Test Rotaları (Endpoint)
Uygulama çalıştırıldıktan sonra, herhangi bir terminal komutuna (POST isteğine) bağımlı kalmadan doğrudan tarayıcınızın adres çubuğundan şu link ile bilet satın alma işlemini anlık olarak test edebilirsiniz:
```text
http://localhost:8080/api/tickets/1/buy-ticket?attendeeName=Yunus&attendeeEmail=ilguny929@gmail.com