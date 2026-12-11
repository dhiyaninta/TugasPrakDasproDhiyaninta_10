package P14;

import java.util.Scanner;

public class RekapLaundry10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukka jumlah jenis layanan: ");
        int jmlLay = input.nextInt();
        System.out.print("Masukkan jumlah hari rekap: ");
        int jmlhari = input.nextInt();
        input.nextLine();

        String[] layanan = new String[jmlLay];
        int[] hargaPerKg = new int[jmlLay];
        String[] hari = new String[jmlhari];
        int[][] beratCucian = new int[jmlLay][jmlhari];

        for (int j = 0; j < jmlhari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        System.out.println("\n=== INPUT DATA LAYANAN ===");
        for (int i = 0; i < jmlLay; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();

            System.out.print("Harga per kg (" + layanan[i] + "): Rp");
            hargaPerKg[i] = input.nextInt();
            input.nextLine();
        }

        dataBerat(beratCucian, layanan, hari);
        tampilkanTabel(beratCucian, layanan, hargaPerKg, hari);
        tampilLayananTertinggi(beratCucian, layanan);

        int idxHariSibuk = hariTersibuk(beratCucian);
        int totalHariSibuk = 0;

        for (int i = 0; i < beratCucian.length; i++) {
            totalHariSibuk += beratCucian[i][idxHariSibuk];
        }
        System.out.println("Hari tersibuk adalah hari " + hari[idxHariSibuk] + " dengan total berat " + totalHariSibuk + " kg.");
        tampilPendapatan(beratCucian, layanan, hargaPerKg);

        input.close();
    

    }
    public static void dataBerat (int[][] data, String[]layanan, String[]hari){
        Scanner input = new Scanner(System.in);
        System.out.println("INPUT DATA BERAT CUCIAN (KG)");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan " + layanan [i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat cucian hari " + hari[j] + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }
    public static void tampilkanTabel (int[][] data, String[]layanan,int[]harga, String[]hari){
        System.out.println("\n================== REKAP BERAT CUCIAN LAUNDRTY ==================");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-8s", hari[j]);
        }
        System.out.println("\n-------------------------------------------------------------------");
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("====================================================================");
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }
    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }
    public static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== RINCIAN PENDAPATAN LAUNDRY ===");
        int totalSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * harga[i];
            totalSemua += pendapatan;
            System.out.println(layanan[i] + " (" + beratLayanan + " kg x Rp" + harga[i] + ") = Rp" + pendapatan);
        }
        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalSemua);
    }
}