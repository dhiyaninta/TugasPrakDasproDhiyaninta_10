package P15;

import java.util.Scanner;

public class rekapnilaiMHS10 {
    public static void main(String[] args) {
        Scanner aldert = new Scanner(System.in);

        int jmlMHS = 0;
        int lulus =0;
        int tidakLulus =0;
        String ulang;

        do {
           if (jmlMHS > 0) {
            aldert.nextLine();
           }
           System.out.print("Nama Mahasiswa: ");
           String nama = aldert.nextLine();

           double kuis;
           do {
            System.out.print("Masukkan nilai kuis: ");
            kuis = aldert.nextInt();
            if (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid");
            }
           } while (kuis < 0 || kuis > 100);
           double uts;
           do {
            System.out.print("Masukkan nilai UTS: ");
            uts = aldert.nextInt();
            if (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid");
            }
           } while (uts < 0 || uts > 100);
           double uas;
           do {
            System.out.print("Masukkan nilai UAS: ");
            uas = aldert.nextInt();
            if (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid");
            }
           } while (uas < 0 || uas > 100);
           double [] tugas = new double[5];
           double totTugas = 0;
           for (int i = 0; i < 5; i++) {
            do {
                System.out.print("Masukkan nilai tugas: ");
                tugas[i] = aldert.nextDouble();
                if (tugas[i] < 0 || tugas[i] > 100){
                    System.out.println("Nilai tidak valid");
                }
            } while (tugas[i] < 0 || tugas[i] > 100);  
            totTugas += tugas[i];
           } 
           double rataTugas = totTugas / 5;
           double NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
           String Status = tentukanStatus(NA);
           System.out.println("Nama: " + nama + " NA: " + NA + " Status: " + Status);
           jmlMHS++;
            if (Status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            do {
                System.out.print("Tambah mahasiswa? (y/t): ");
                ulang = aldert.next();
            } while (!ulang.equalsIgnoreCase("y") && !ulang.equalsIgnoreCase("t"));

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("TEKAP NIMAI AKHIR MAHASISWA");
        System.out.println("Jumlah Mahasiswa: "+ jmlMHS);
        System.out.println("Jumlah lulus: " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);

        
    }
    public static double hitungNilaiAkhir(double kuis, double UTS, double UAS, double tugas){
        double NA = (0.35 * kuis) + (0.15 * UTS) + (0.3 * UAS) + (0.2 * tugas);
        return NA;
    }
    public static String tentukanStatus (double NA){
        String status = "";
        if (NA > 50){
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
}
