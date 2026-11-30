package P13;

import java.util.Scanner;

public class Tugas110 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlahresponden = 2;
        int Pertanyaan = 6;
        int[][] survei = new int[jumlahresponden][Pertanyaan];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Input nilai responden ke-" + (i + 1));
            for (int j = 0 ;j < survei[i].length; j++) {
                int nilai= 0;
                do{
                System.out.print("Nilai Pertanyaan " + (j + 1) + ": ");
                nilai= input.nextInt();
                    if(nilai < 1 || nilai > 5){
                    System.out.println("Nilai tidak valid, nilai harus ada pada rentang 1-5");
                    }
                } while (nilai < 1 || nilai > 5);
                    survei[i][j] = nilai;
            }

        }
        System.out.println("\n=================================\n");
        for (int i = 0; i < jumlahresponden; i++) {
            int totalResponden = 0;
            for (int j = 0; j < Pertanyaan; j++) {
                totalResponden += survei[i][j];
            }
            double rataRes = (double) totalResponden/Pertanyaan;
            System.out.println("Nilai rata rata responden ke-" + ( i+ 1) + ": " + rataRes);
        } 
        System.out.println("\n==================================\n");
        for (int j = 0; j < Pertanyaan; j++) {
            int totalPertanyaan = 0;

            for (int i = 0; i < jumlahresponden; i++) {
                totalPertanyaan += survei[i][j];
            }
            double rataPer = (double) totalPertanyaan/jumlahresponden;
            System.out.println("Nilai rata rata Pertanyaan ke-" + ( j+ 1) + ": " + rataPer);  
             
        }
        System.out.println("\n===================================\n");
        int totKes = 0;
        int totData = jumlahresponden * Pertanyaan;

        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                totKes += survei[i][j];
            }
            double rataSemua = (double) totKes/ totData;
            System.out.println("Total nilai rata rata seluruhnya: " + rataSemua);
            
        }
    }
}