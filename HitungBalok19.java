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

        int p1 = 4, l1 = 3, t1 = 5;
        int luasPermukaan1 = 2 * ((p1 * l1) + (p1 * t1) + (l1 * t1));
        int volume1 = p1 * l1 * t1;
        System.out.println("Balok 1: Luas permukaan = " + luasPermukaan1 + ", Volume = " + volume1);

        int p2 = 6, l2 = 2, t2 = 4;
        int luasPermukaan2 = 2 * ((p2 * l2) + (p2 * t2) + (l2 * t2));
        int volume2 = p2 * l2 * t2;
        System.out.println("Balok 2: Luas permukaan = " + luasPermukaan2 + ", Volume = " + volume2);

        int p3 = 10, l3 = 5, t3 = 3;
        int luasPermukaan3 = 2 * ((p3 * l3) + (p3 * t3) + (l3 * t3));
        int volume3 = p3 * l3 * t3;
        System.out.println("Balok 3: Luas permukaan = " + luasPermukaan3 + ", Volume = " + volume3);

        input.close();
    }
}
