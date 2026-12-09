import java.util.Scanner;

public class TabungKerucut19 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n=== BANGUN RUANG TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.println("Pilih menu: ");
            menu = sc.nextInt();

            if (menu >= 1 && menu <= 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = sc.nextDouble();
                double t = 0;

                if (menu != 1) {
                    System.out.print("Masukkan tinggi (t): ");
                    t = sc.nextDouble();
                }

                switch (menu) {
                    case 1:
                        System.out.printf("Luas lingkaran = %.2f%n", luasLingkaran(r));
                        break;
                    case 2:
                        System.out.printf("Volume tabung = %.2f%n", volumeTabung(r, t));
                        break;
                    case 3:
                        System.out.printf("Luas permukaan tabung = %.2f%n", luasPermukaanTabung(r, t));
                        break;
                    case 4:
                        System.out.printf("Volume kerucut = %.2f%n", volumeKerucut(r, t));
                        break;
                }
            } else if (menu != 0) {
                System.out.println("Menu tidak tersedia");
            }
        } while (menu != 0);

        System.out.println("Program selesai.");
        sc.close();
    }
}