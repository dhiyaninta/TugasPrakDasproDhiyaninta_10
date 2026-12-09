package P14;

import java.util.Scanner;

public class HitungBalok10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();
        L = hitungLuas(p, l);
        int LuPer = hitungLuasPermukaanBalok(p, l, t);
        vol = hitungVolume(t, p, l);

        System.out.println("Luas: " + L);
        System.out.println("Luas Permukaan: " + LuPer);
        System.out.println("Volume: " + vol);       

        input.close();

    }
    static int hitungLuas (int p, int l){
        return p * l;
    }
    static  int hitungLuasPermukaanBalok(int p, int l, int t){
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) *tinggi;
        return volume;
    }
}
