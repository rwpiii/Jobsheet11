import java.util.Scanner;

public class BankSampah19 {
    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        sc.close();
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n+--- Data Setoran ---+");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", (i + 1), setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\n+--- Saldo tiap nasabah ---+");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.printf("Nasabah ke-%d: Rp%,.0f%n", (i + 1), saldo);
        }

        System.out.printf("%nTotal setoran: %,.2f kg%n", totalSetoran(setoran));

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("Setoran terbanyak: Nasabah ke-%d (%.2f kg)%n", (idx + 1), setoran[idx]);

        sc.close();
    }
}