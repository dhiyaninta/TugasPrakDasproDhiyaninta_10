package P14;

import java.util.Scanner;

public class Kafe10 {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       System.out.print("Masukkan nama pelanggan: ");
       String nama = input.nextLine();
       System.out.print("Apakah anda member(y/n): ");
       String Member = input.nextLine();
       boolean isMember = Member.equalsIgnoreCase("y");
       System.out.print("Masukkan jam kunjung (0-24): ");
       int jamKunjung = input.nextInt();
       System.out.print("Masukkan jumlah item: ");
       int item = input.nextInt();
       System.out.print("Masukkan menu: ");
       int pilMenu = input.nextInt();

       int totBayar = hitungTotalHarga10(pilMenu, item);
       System.out.println("Total harga pesanan: Rp " + totBayar);

       menu(nama, isMember, jamKunjung);
    }
    public static void menu(String namaPelanggan, boolean  isMember, int jamKunjung){
       System.out.println("Selamat Datang, " + namaPelanggan);
        if(isMember){
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian");
        } else if(jamKunjung >=14 && jamKunjung <= 16){
            System.out.println("Happy hour! Diskon 20% untuk semua minuman");
        } else{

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
    public static int hitungTotalHarga10(int pilihMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTot = hargaItems[pilihMenu - 1] * banyakItem;
        return hargaTot;
    }
    
}
