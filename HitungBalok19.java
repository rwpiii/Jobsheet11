import java.util.Scanner;

public class HitungBalok19 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + vol);

        System.out.println("Balok 1: Luas permukaan = " + hitungLuasPermukaanBalok(4, 3, 5) + ", Volume = " + hitungVolume(5, 4, 3));

        System.out.println("Balok 2: Luas permukaan = " + hitungLuasPermukaanBalok(6, 2, 4) + ", Volume = " + hitungVolume(4, 6, 2));

        System.out.println("Balok 3: Luas permukaan = " + hitungLuasPermukaanBalok(10, 5, 3) + ", Volume = " + hitungVolume(3, 10, 5));

        input.close();
    }
}
