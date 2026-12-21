public class Main {
    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 2 | Mehmet Cem Erkan | 250053439");
        System.out.println("------------------------------------------------------------");

        Gonderi[] gonderiler = {
                new StandartGonderi("KG100101", "Ahmet Yılmaz", "Ayşe Demir", 3.5),
                new StandartGonderi("KG100102", "Mehmet Kaya", "Zeynep Çelik", 10.0),
                new EkspresGonderi("KG200101", "Ali Veli", "Fatma Şahin", 2.0, true),
                new EkspresGonderi("KG200102", "Caner Öz", "Selin Ak", 5.0, false),
                new SogukZincirGonderi("KG300101", "Ege Medikal", "Antalya Şehir Hastanesi", 4.0, -18),
                new SogukZincirGonderi("KG300102", "Taze Gıda Ltd.", "Kıyı Restoran", 8.0, 4),
                new UluslararasiGonderi("KG400101", "Anadolu İhracat", "Berlin GmbH", 6.0, "Almanya", 220.0),
                new UluslararasiGonderi("KG400102", "Akdeniz Tekstil", "London Trading", 12.0, "İngiltere", 350.0)
        };


        System.out.println("=== GÖNDERİ ETİKETLERİ ===");
        for (int indeks = 0; indeks < gonderiler.length; indeks++) {
            gonderiler[indeks].etiketYazdir();
        }

        double toplamCiro = 0.0;
        double enYuksekUcret = gonderiler[0].ucretHesapla();
        String enPahaliTakipNo = gonderiler[0].getTakipNo();
        int toplamTeslimGunu = 0;

        for (int indeks = 0; indeks < gonderiler.length; indeks++) {
            double mevcutUcret = gonderiler[indeks].ucretHesapla();
            toplamCiro += mevcutUcret;
            toplamTeslimGunu += gonderiler[indeks].teslimGunu();

            if (mevcutUcret > enYuksekUcret) {
                enYuksekUcret = mevcutUcret;
                enPahaliTakipNo = gonderiler[indeks].getTakipNo();
            }
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;
        System.out.println("\n=== GENEL İSTATİSTİKLER ===");
        System.out.println("Toplam Gönderi Sayısı : " + gonderiler.length);
        System.out.println("Toplam Ciro           : " + toplamCiro + " TL");
        System.out.println("En Pahalı Gönderi     : " + enPahaliTakipNo + " (" + enYuksekUcret + " TL)");
        System.out.println("Ortalama Teslim Günü  : " + ortalamaTeslimGunu + " gün");

        int ayniGunEkspresSayisi = 0;
        for (int indeks = 0; indeks < gonderiler.length; indeks++) {
            if (gonderiler[indeks] instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[indeks];
                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Aynı Gün Ekspres Adedi: " + ayniGunEkspresSayisi);

        System.out.println("\n=== İNDİRİMLİ ÜCRET ÖRNEĞİ ===");
        System.out.println(gonderiler[2].getTakipNo() + " normal ücret      : " + gonderiler[2].ucretHesapla() + " TL");
        System.out.println(gonderiler[2].getTakipNo() + " %15 indirimli ücret: " + gonderiler[2].ucretHesapla(15) + " TL");

        // 7. Soyut sınıfı doğrudan örneklemeye çalışan yorum satırı (Rapor için açıp derleme hatasını alın)
        // Gonderi hataliGonderi = new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0);
    }
}