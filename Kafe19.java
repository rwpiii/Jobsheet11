import java.util.Scanner;

public class Kafe19 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan. ");
    }

    public static int hitungTotalHarga19(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
        
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equals("DISKON50")) {
            persen += total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            persen += total * 30 / 100;
        } else if (!kodePromo.isEmpty()) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {                       
            persen += 10;     
        }
        
        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member? (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        Menu(nama, isMember);

        int totalSemua = 0;

    while (true) {
        System.out.print("\nMasukkan nomor menu (1-6, 0 untuk selesai): ");
        int pilihanMenu = sc.nextInt();

        if (pilihanMenu == 0) {
            break;
            }
        
        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        totalSemua += hitungTotalHarga19(pilihanMenu, banyakItem);
        }
        sc.nextLine();

        System.out.print("Masukkan kode promo (kosongkan jika tidak ada): ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalSemua, kodePromo, isMember);
        int totalBayar = totalSemua - diskon;

        System.out.println("\nTotal harga     : Rp " + totalSemua);
        System.out.println("Diskon          : Rp " + diskon);
        System.out.println("Total dibayar   : Rp " + totalBayar);

        sc.close();
    }
}