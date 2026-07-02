
# Apache Kafka Event-Driven Java Application

Bu proje, Docker üzerinde koşan bir Apache Kafka Broker altyapısı kullanarak, özelleştirilmiş (custom) bir Java nesnesini gerçek zamanlı olarak üreten (Producer) ve tüketen (Consumer) entegre bir event-driven uygulama simülasyonudur.

##  Proje Yapısı

* **kafka-producer:** Custom Java nesnesini JSON formatına serialize ederek Kafka kuyruğuna fırlatan Maven projesi.
* **kafka-consumer:** Kafka kuyruğunu sürekli dinleyerek (polling) gelen JSON verisini deserialize eden ve konsola basan Maven projesi.

---

##  Kurulum ve Çalıştırma Kuralları

### 1. Altyapının Ayağa Kaldırılması (Docker)
Proje ana dizininde terminali açarak Kafka altyapısını arka planda başlatın:
```bash
docker-compose up -d

```

### 2. Tüketici (Consumer) Uygulamasının Başlatılması

Kuyruğa gelecek mesajları anlık yakalamak için başka bir terminal sekmesinde consumer projesini ayağa kaldırın:

```bash
cd kafka-consumer
mvn clean package
mvn exec:java -Dexec.mainClass="com.example.App"

```

### 3. Üretici (Producer) Uygulamasının Tetiklenmesi

Kuyruğa resmi ödev verisini göndermek için producer projesini çalıştırın:

```bash
cd kafka-producer
mvn clean package
mvn exec:java -Dexec.mainClass="com.example.App"

```

---

##  Örnek Çıktı (Konsol Verisi)

Sistem başarıyla tetiklendiğinde Consumer konsolunda aşağıdaki veri akışı doğrulanmıştır:

```text
>>> [CONSUMER] Dinlemede, nesne bekleniyor...
<<< [CONSUMER] Konsola Yazdirilan Custom Nesne (JSON): {"id":2026, "content":"Esra Gunes - Kafka Assignment 6 Local Test Successful!"}

