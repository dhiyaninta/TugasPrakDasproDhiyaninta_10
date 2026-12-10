package P14;

import java.util.Scanner;

public class KubusLimas10 {
    public static void main(String[] args) {
        int pilihan, s, t;
        Scanner input = new Scanner(System.in);

        do{ 
            System.out.println("MENU KUBUS & LIMAS PERSEGI");
            System.out.println("1. Hitung Luas Persegi");
            System.out.println("2. Hitung Volume Kubus");
            System.out.println("3. Hitung Luas Permukaan Kubus");
            System.out.println("4. Hitung Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
        
            if(pilihan == 0){
                break;
            }

            if (pilihan >= 1 || pilihan <= 3){
                do{
                    System.out.print("Masukkan panjang sisi Persegi: ");
                    s = input.nextInt();
                    if (s <= 0){
                        System.out.println("Sisi harus lebih dari 0!");
                    }
                } while (s <= 0);

                    if (pilihan == 1){
                        int L = luasPersegi(s);
                        System.out.println("Luas Persegi adalah: " + L);
                    } else if (pilihan == 2){
                        int vol = volumeKubus(s);
                        System.out.println("Volume Kubus adalah: " + vol);
                    } else{
                        int lp = luasPermukaanKubus(s);
                        System.out.println("Luas Permukaan kubus adalah: " + lp);
                    }

            }else if (pilihan == 4) {
                do { 
                    System.out.println("Masukkan sisi alas: ");
                    s = input.nextInt();
                    if (s <= 0) {
                        System.out.println("Sisi harus lebih dari 0!");
                    }
                } while (s <= 0);
                    do {
                        System.out.println("Masukkan tinggi limas: ");
                        t = input.nextInt();
                        if (t <= 0){
                            System.out.println("Tinggi harus lebih dari 0");
                        }
                    } while (t <= 0);
                        System.out.println("Volume limas persegi adalah: "+ volumeLimasPersegi(s, t));
        } else if (pilihan == 0) {
            System.out.println("Program selesai. Terima kasih!");
        } else {
            System.out.println("Pilihan tidak valid!");
        }
        } while (pilihan != 0);
        input.close();
        
    }
    
    public static int luasPersegi (int s){
        int l = s * s;
        return l;
    }
    public static int volumeKubus (int s){
        int volume = s * s * s;
        return volume;
    }
    public static int luasPermukaanKubus (int s){
        int LP = 6 * s * s;
        return LP;
    }
    public static double volumeLimasPersegi(int s, int t) {
        return (luasPersegi(s) * t) / 3.0;
    }

}

    