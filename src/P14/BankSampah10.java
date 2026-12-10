package P14;

import java.util.Scanner;

public class BankSampah10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = input.nextInt();
        double[] dataSetoran = inputSetoran(n);
        System.out.println("Data setoran: " + dataSetoran);

        double tot = totalSetoran(dataSetoran);
        System.out.println("Total seluruh setoran: " + tot);

        System.out.println("Rincian saldo nasabah");
        double hargaPerKg = 3000;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " (" + dataSetoran[i] + " kg): Rp" + saldo);
        }
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("Nasabah dengan setoran terbanyak adalah Nasabah ke-" + (idxTerbanyak + 1) + " dengan berat " + dataSetoran[idxTerbanyak] + " kg.");

    }
    public static double [] inputSetoran(int n){
        double[] setoran = new double[n];
        System.out.println("Berat setoran sampah");
        for (int i = 0; i < n ; i++){
            Scanner input = new Scanner(System.in);
            System.out.print("Masukkan berat setoran sampah nasabah ke -" + (i + 1)+ ": ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }
    public static void tampilSetoran(double[] setoran) {
        System.out.println("Daftar Setoran Sampah Nasabah");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    public static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }
}