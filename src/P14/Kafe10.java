package P14;

import java.util.Scanner;

public class Kafe10 {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       String nama = "Andi";
       ubahNama(nama);
       System.out.println("Di main: " + nama);
      
    }
    public static void menu(String namaPelanggan, boolean  isMember){
       System.out.println("Selamat Datang, " + namaPelanggan);
        if(isMember){
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian");
        }
        System.out.println("===== MENU RESTO KAFE =====");   
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappucino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("===========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan");
    }
    public static void ubahNama(String nama){
        nama = "Tamu";
        System.out.println("Di dalam fungsi: " + nama);
    }
}
