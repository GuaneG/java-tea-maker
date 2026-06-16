# Tea Maker (SE3317)

Java Swing ile geliştirilmiş bir **Çay Makinesi simülasyonu**. SE3317 (Yazılım Mühendisliği) dersi kapsamında, klasik **GoF tasarım desenlerini** ve **MVC** mimarisini bir arada göstermek için yazılmıştır.

Kullanıcı kaç fincan dolduracağını girer, çay yapar veya su kaynatır; makine durumlarını LED göstergelerle takip eder, günlük/aylık fincan tüketimini bir MySQL veritabanında loglar ve aşırı tüketimde sağlık uyarısı gösterir.

## Özellikler

- **Durum makinesi**: EMPTY → IDLE → MAKING TEA / BOILING WATER → DONE → (RESET) → EMPTY
- **Çay yapma** ve **su kaynatma** işlemleri (zamanlayıcı ile simüle edilir)
- **LED göstergeler** ile anlık makine durumu
- Her işlemin **veritabanına loglanması** (tarih, fincan sayısı, işlem türü)
- **Aylık toplam fincan** sorgulama
- Günlük eşik aşıldığında dinamik eklenen **sağlık uyarısı**
- Gün ve tarih bilgisinin gösterimi

## Kullanılan Tasarım Desenleri

| Desen | Konum | Açıklama |
|-------|-------|----------|
| **MVC** | `model/`, `view/`, `controller/` | Katmanların ayrılması |
| **State** | `model/states/`, `MachineState` | Makinenin durum geçişleri (Empty, Idle, Tea, Boiling, Done) |
| **Strategy** | `model/strategies/`, `BrewStrategy` | Çay yapma / su kaynatma davranışları (süre, işlem adı) |
| **Observer** | `model/observer/ModelObserver` | Model değişince View'ın otomatik güncellenmesi |
| **Decorator** | `model/messages/` | Temel mesaja sağlık uyarısının eklenmesi (`HealthWarningDecorator`) |
| **Composite** | `model/composite/` | UI bileşenlerini ortak arayüzle gruplama (`UIComponent`, `UIGroup`, `UIIndicator`, `UILabel`) — *bkz. not* |
| **Repository / DAO** | `model/db/` | Veritabanı erişiminin soyutlanması (`CupLogRepository`, `Database`) |

> **Not (Composite):** `model/composite/` altındaki sınıflar Composite desenini tam olarak uygular — `UIGroup` (composite) tek tek `UIIndicator` / `UILabel` (leaf) bileşenlerini `setEnabled` ile birlikte yönetebilir. Ancak bu sınıflar şu an `TeaMakerView` ile **henüz entegre edilmemiştir**; arayüz Swing bileşenlerini doğrudan kullanır. Yani desen referans amaçlı mevcuttur, akışta aktif kullanılmaz.

## Proje Yapısı

```
se3317/
├── Main.java                       # Uygulama giriş noktası (Swing başlatır)
├── databasecodes.sql               # Veritabanı ve tablo oluşturma scripti
├── controller/
│   └── TeaMakerController.java      # UI olaylarını modele bağlar
├── model/
│   ├── TeaMakerModel.java           # Ana iş mantığı / durum + strateji yönetimi
│   ├── MachineState.java            # Durum arayüzü
│   ├── states/                      # State deseni: Empty, Idle, Tea, Boiling, Done
│   ├── strategies/                  # Strategy deseni: BrewStrategy + uygulamaları
│   ├── observer/                    # Observer deseni: ModelObserver
│   ├── messages/                    # Decorator deseni: Message + HealthWarningDecorator
│   ├── composite/                   # Composite deseni: UIComponent, UIGroup, ...
│   └── db/                          # Veritabanı katmanı: Database, CupLogRepository
└── view/
    └── TeaMakerView.java            # Swing arayüzü (JFrame, ModelObserver)
```

## Gereksinimler

- **Java JDK 8+**
- **MySQL Server** (localhost:3306)
- **MySQL Connector/J** (JDBC sürücüsü) — classpath'e eklenmelidir

## Kurulum

### 1. Veritabanını oluştur

```bash
mysql -u root -p < databasecodes.sql
```

Bu script `se3317` veritabanını ve `cup_log` tablosunu oluşturur:

```sql
cup_log(id, log_date, cups, action, created_at)
```

### 2. Veritabanı bağlantısını ayarla

Bağlantı bilgileri **ortam değişkenlerinden** okunur (bkz. [model/db/Database.java](model/db/Database.java)). Şifre artık kaynak koda gömülü değildir; kendi bilgilerini ortam değişkeniyle ver:

| Değişken | Varsayılan | Açıklama |
|----------|------------|----------|
| `DB_URL` | `jdbc:mysql://localhost:3306/se3317` | JDBC bağlantı adresi |
| `DB_USER` | `root` | Kullanıcı adı |
| `DB_PASSWORD` | *(boş)* | Şifre |

```bash
# Windows (PowerShell)
$env:DB_PASSWORD = "kendi-sifren"

# Linux/macOS
export DB_PASSWORD="kendi-sifren"
```

Ayarlanmazsa yerel geliştirme için yukarıdaki varsayılanlar kullanılır.

### 3. Derle ve çalıştır

JDBC sürücüsünü (örn. `mysql-connector-j.jar`) classpath'e ekleyerek:

```bash
# Derleme
javac -cp ".;lib/mysql-connector-j.jar" Main.java controller/*.java model/*.java model/**/*.java view/*.java

# Çalıştırma (Windows)
java -cp ".;lib/mysql-connector-j.jar" Main

# Çalıştırma (Linux/macOS — ayraç ':' olur)
java -cp ".:lib/mysql-connector-j.jar" Main
```

## Kullanım

1. **Filled** alanına fincan sayısını gir ve `FILLED` tuşuna bas → makine `IDLE` durumuna geçer.
2. `START` ile çay yap veya `BOIL WATER` ile su kaynat → ilgili LED yanar, zamanlayıcı dolunca `DONE` olur ve işlem veritabanına loglanır.
3. `Total Cups` ile içinde bulunulan ayın toplam fincan sayısını gör.
4. `RESET` ile makineyi `EMPTY` durumuna döndür.
5. Günlük eşik (varsayılan **10** fincan) aşıldığında mesaj panelinde **sağlık uyarısı** belirir.
