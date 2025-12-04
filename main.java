import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static class Nesne {
        String ad;
        int miktar;

        Nesne(String ad, int miktar) {
            this.ad = ad;
            this.miktar = miktar;
        }
    }

    static ArrayList<Nesne> envanter = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== KUANTUM AMBARI KONTROL PANELI ===");
            System.out.println("1. Yeni Nesne Ekle");
            System.out.println("2. Envanteri Listele");
            System.out.println("3. Nesne Ara");
            System.out.println("4. Nesne Sil");
            System.out.println("5. Cikis");
            System.out.print("Seciminiz: ");

            int secim = input.nextInt();
            input.nextLine(); // buffer temizleme

            switch (secim) {
                case 1:
                    nesneEkle();
                    break;
                case 2:
                    envanterListele();
                    break;
                case 3:
                    nesneAra();
                    break;
                case 4:
                    nesneSil();
                    break;
                case 5:
                    System.out.println("Program kapatildi.");
                    return;
                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }

    static void nesneEkle() {
        System.out.print("Nesne adi: ");
        String ad = input.nextLine();

        System.out.print("Miktar: ");
        int miktar = input.nextInt();
        input.nextLine();

        envanter.add(new Nesne(ad, miktar));
        System.out.println("Nesne eklendi!");
    }

    static void envanterListele() {
        if (envanter.isEmpty()) {
            System.out.println("Envanter boş.");
            return;
        }

        System.out.println("\n--- Envanter ---");
        for (Nesne n : envanter) {
            System.out.println("Ad: " + n.ad + " | Miktar: " + n.miktar);
        }
    }

    static void nesneAra() {
        System.out.print("Aranacak nesnenin adini girin: ");
        String aranan = input.nextLine();

        for (Nesne n : envanter) {
            if (n.ad.equalsIgnoreCase(aranan)) {
                System.out.println("Bulundu → " + n.ad + " | Miktar: " + n.miktar);
                return;
            }
        }

        System.out.println("Bu isimde bir nesne bulunamadi.");
    }

    static void nesneSil() {
        System.out.print("Silinecek nesnenin adini girin: ");
        String silinecek = input.nextLine();

        for (Nesne n : envanter) {
            if (n.ad.equalsIgnoreCase(silinecek)) {
                envanter.remove(n);
                System.out.println("Nesne silindi!");
                return;
            }
        }

        System.out.println("Bu isimde bir nesne yok.");
    }
}
