package P13;

import java.util.Scanner;

public class Tugas110 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlahresponden = 10;
        int Pertanyaan = 6;
        int[][] survei = new int[jumlahresponden][Pertanyaan];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Input nilai responden ke-" + (i + 1));
            for (int j = 0 ;j < survei[i].length; j++) {
                int nilai= -1;
                do{
                System.out.print("Nilai Pertanyaan " + (j + 1) + ": ");
                nilai= input.nextInt();
                    if(nilai < 1 || nilai > 5){
                    System.out.println("Nilai tidak valid, nilai harus ada padda rentang 1-5");
                    }
                } while (nilai < 1 || nilai > 5);
                    survei[i][j] = nilai;
            }
        }
    }
}

