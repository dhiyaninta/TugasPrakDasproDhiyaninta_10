package P15;

import java.util.Scanner;

public class rekapPegawai10 {
    public static void main(String[] args) {
        Scanner aldert = new Scanner(System.in);
        
        System.out.print("MAsukkan jumlah pegawai: ");
        int jmlPeg = aldert.nextInt();
        aldert.nextLine();

        String[] nama = new String[jmlPeg];
        int[][] jamKerja = new int [jmlPeg][5];
        int [] totPerHar = new int [5];

        for (int i = 0; i < jmlPeg; i++) {
            System.out.print("Masukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i]= aldert.nextLine();
            aldert.nextLine();

            int totJamPeh = 0;
            int[] jamSatuPeg = new int [5];

            for (int j = 0; j < 5; j++) {
                int jam;
                do { 
                    System.out.print("Jam kerja hari ke-" + (j +1) + " (0-12 jam: ");
                    jam = aldert.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("jam tidak valid");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
                jamSatuPeg[j] = jam;
                totJamPeh += jam;
                totPerHar[j] += jam;
            }
            int jamTerbanyak = cariJamKerjaTerbanyak(jamSatuPeg);
            String status= tentukanStatus(totJamPeh);

            System.out.println("-> " + nama[i] + " | Total jam: " + totJamPeh + " | Jam terbanyak sehari: " + jamTerbanyak+ " | Status: " + status);
        }
        int maxHariJam = totPerHar[0];
        int hariTertinggi = 1;
        System.out.println("\n=== Rekap Total Jam Kerja Per Hari ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totPerHar[j] + " jam");
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + hariTertinggi + " (" + maxHariJam + " jam)");


    }
    public static int cariJamKerjaTerbanyak (int[] jamPegaawai){
        int maks = jamPegaawai[0];
        for (int i = 0; i < jamPegaawai.length; i++) {
            if (jamPegaawai[i] > maks) {
                maks = jamPegaawai[i];
            }
        }
        return maks;
    }
    public static String tentukanStatus(int totJam){
        String status = "";
        if (totJam > 40) {
            status = "LEMBUR";
        } else{
            status = "TIDAK LEMBUR";
        }
        return status;
    }
}
