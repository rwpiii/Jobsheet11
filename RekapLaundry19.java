import java.util.Scanner;

public class RekapLaundry19 {

    static void inputLayanan(Scanner sc, String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    static void inputData(Scanner sc, int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data.length; j++) {
           System.out.printf("%10s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s %-10s", layanan[i], "Rp" + harga[i]);
            for (int j = 0; j < data.length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan cucian tertinggi: " + layanan[idxTertinggi]);
        System.out.println("Total berat: " + totalPerLayanan(data, idxTertinggi) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari = totalHari + data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
            totalPendapatan = totalPendapatan + pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(sc, layanan, harga);
        inputData(sc, data, layanan);

        System.out.println("\n===== DATA CUCIAN (kg) =====");
        tampilData(data, layanan, harga);

        System.out.println("\n===== TOTAL PER LAYANAN =====");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1));

        System.out.println("\n===== PENDAPATAN =====");
        tampilPendapatan(data, layanan, harga);
    }
}