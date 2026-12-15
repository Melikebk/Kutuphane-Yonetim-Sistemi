# 📚 Kütüphane Yönetim Sistemi

JavaFX ve Java veri yapıları kullanılarak geliştirilmiş, MVC mimarisine sahip masaüstü kütüphane otomasyon ve stok takip uygulamasıdır.

## 📌 Projenin Amacı

Bu proje ile:

* Kütüphanedeki kitapların, üyelerin ve ödünç/iade kayıtlarının düzenli tutulması
* Özel veri yapıları ile hızlı arama, ekleme, silme ve güncelleme işlemleri
* Tür bazlı kitap dağılımının grafiksel olarak izlenmesi
* Kullanıcı dostu ve güvenli bir yönetim arayüzü sağlanması amaçlanmıştır.

---

## 🛠️ Kullanılan Teknolojiler

* Java
* JavaFX
* Maven (`pom.xml`)
* Dosya tabanlı kalıcı veri saklama (`File I/O`)
* Özel veri yapıları:
  * Tek Yönlü Bağlı Liste (Singly Linked List)
  * İkili Arama Ağacı (Binary Search Tree - BST)
  * HashMap (Tür bazlı istatistiksel sayım)

---

## 📁 Proje Yapısı

* `src/main/java/baslangic/` → `Main.java` (Uygulama başlatıcı)
* `src/main/java/Controller/` → JavaFX ekran kontrolcüleri ve form doğrulamaları
* `src/main/java/fxml/` → JavaFX arayüz tasarım dosyaları (`.fxml`)
* `src/main/java/kontroller/` → İş mantığı ve veri yapıları (`KitapYoneticisi`, `UyeYoneticisi`, `OduncIslemleri`, `AdminYoneticisi`)
* `src/main/java/modeller/` → Temel veri sınıfları (`Kitap`, `Uye`, `Odunc`)
* `src/main/java/uygulama/` → `VeriMerkezi` (Merkezi erişim katmanı)

---

## 🚀 Özellikler

### 📊 Ana Panel ve İstatistiksel Görünüm

* Yönetici girişi ve kütüphane bilgilendirme ekranı
* Kitap türlerine göre anlık dağılım grafiği (`PieChart`)

<img width="1917" height="1015" alt="ana_ekran" src="https://github.com/user-attachments/assets/a6bffaaf-ded1-4d88-890d-b89fe5a945d9" />
-
<img width="1917" height="1017" alt="ana_panel_grafik" src="https://github.com/user-attachments/assets/1f375d0c-d3bb-426e-a004-9dccb1f64d27" />


### 📖 Kitap İşlemleri

* Otomatik artan benzersiz ISBN üretimi ile kitap ekleme
* Kayıtlı kitapları listeleme ve ISBN ile hızlı arama
* Kitap bilgilerini güncelleme ve silme

<img width="1917" height="1017" alt="kitap_ekleme_sayfası" src="https://github.com/user-attachments/assets/9ef2e767-a35c-4b32-9074-c5ff521da919" />
-
<img width="1917" height="1020" alt="kitap_listesi" src="https://github.com/user-attachments/assets/f865876c-9008-43cd-b3ee-f37ef70bc317" />
-
<img width="1917" height="1020" alt="kitap_silme_sayfası" src="https://github.com/user-attachments/assets/17941f69-5c68-495b-89e8-a4b7a2e0d6da" />

### 👥 Üye İşlemleri

* Yeni üye kaydı oluşturma
* Üye listeleme, bilgilerini güncelleme ve silme

<img width="1100" height="1020" alt="üye_ekleme_sayfası" src="https://github.com/user-attachments/assets/e7dc8e8d-02be-4b4e-ac27-23137aa15cf9" />
-
<img width="1917" height="1015" alt="üye_listeleme_ekranı" src="https://github.com/user-attachments/assets/d107e57d-9a1f-471d-900d-2373b81737c3" />
-
<img width="1461" height="1018" alt="üye_güncelleme_sayfası" src="https://github.com/user-attachments/assets/19a37fc8-e12e-404c-8633-67d586046378" />


### 🔄 Ödünç ve İade İşlemleri

* Üyelere kitap ödünç verme ve iade alma süreçlerinin takibi

<img width="1917" height="1021" alt="ödünc_verme_sayfası" src="https://github.com/user-attachments/assets/b6351319-474a-4094-aeab-467db24b9f65" />

---

## ▶️ Çalıştırma

Terminal üzerinden Maven ile çalıştırmak için:

* `mvn clean javafx:run`

veya IDE (Eclipse / IntelliJ) üzerinden:

* `Main.java` → Run

---

## 💾 Veri Dosyaları

* `data/` → Kitap, üye, ödünç ve yönetici kayıtlarının kalıcı olarak saklandığı veri dosyaları

---

## 🧠 Kullanılan Veri Yapıları

* **Singly Linked List (Bağlı Liste)** → Tüm kitap kayıtlarının dinamik olarak bellekte tutulması ve sıralı dosya yazma/okuma işlemleri
* **Binary Search Tree (BST)** → ISBN numarasına göre ortalama O(log n) karmaşıklıkta hızlı kitap arama
* **HashMap** → Kitap türlerine göre stok ve dağılım istatistiklerinin hesaplanması

---
