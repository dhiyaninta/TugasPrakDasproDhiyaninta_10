package P15;

import java.util.Scanner;

public class KecepatanInternet10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[]hasilUji = new int[5];
        int jmlGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i+1) + ": ");
            hasilUji[i] = input.nextInt();
            if (hasilUji[i] == 0) {
                jmlGagal++;
            }
        }
        double rataRata = hitungRataRata(hasilUji, jmlGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("Jumlah uji gagal adalah: " + jmlGagal);
        System.out.println("Rata-rata uji berhasil adalah: " + rataRata);
        System.out.println("Status: " + status);
    }
    public static double hitungRataRata(int[] hasilUji, int jmlGagal){
        int jmlBerhas = 0;
        double totberhas = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] != 0) {
                totberhas += hasilUji[i];
                jmlBerhas++;
            }
        }
        if (jmlBerhas == 0 || jmlGagal == hasilUji.length) {
            return  0.0;
        } 
        return totberhas / jmlBerhas;
    }
    public static String tentukanStatus (double rataRata){
        String status = " ";
        if (rataRata > 20) {
            status = "LAYAK";
        }else{
            status = "TIDAK LAYAK";
        }
        return status;
    }
}
