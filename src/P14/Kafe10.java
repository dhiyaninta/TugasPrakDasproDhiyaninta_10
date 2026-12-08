package P14;

import java.util.Scanner;
public class Kafe10 {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int totSel = 0;

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();
        System.out.print("Apakah anda member(y/n): ");
        String Member = input.nextLine();
        boolean isMember = Member.equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-24): ");
        int jamKunjung = input.nextInt();

        menu(nama, isMember, jamKunjung);

       while(true){

        System.out.print("Masukkan menu: ");
        int pilMenu = input.nextInt();
        if (pilMenu < 1 || pilMenu > 6){
            System.out.println("Menu tida tersedia, input ulang");
            continue;
        }
        System.out.print("Masukkan jumlah item: ");
        int item = input.nextInt();
        if ( item < 1){
            System.out.println("Jumlah item tidak valid");
            break;
        }
       
        int totBayar = hitungTotalHarga10(pilMenu, item);
        totSel += totBayar;
        System.out.println("Total harga pesanan: Rp " + totBayar);
 
        System.out.print("Apakah ada pesnan lain? (y/n): ");
        String Lanjut = input.next();


        if(!Lanjut.equalsIgnoreCase("y")){
            break;
        }

}
    System.out.print("Masukkan kode promo: ");
    String kodePro = input.next();

    double besarDis = hitungDiskon(totSel, kodePro, isMember);
    double totAKhir = totSel - besarDis;
    System.out.println("Total seluruhnya: Rp " + totSel);
    System.out.println("Besar diskon  : Rp " + besarDis);
    System.out.println("Total bayar   : Rp " + totAKhir);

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
    public static int hitungDiskon(int total, String kodePromo, boolean isMember){
        int diskonPromo = 0;
        if(kodePromo.equals("DISKON50")){
            diskonPromo = (total * 50)/100;
        } else if(kodePromo.equals("DISKON30")){
            diskonPromo = (total * 30) / 100;
        } else{
            System.out.println("Kode promo invalid");
        }

        int diskonMember = 0;
        if(isMember){
            diskonMember = (total * 10)/ 100;
        }
        return diskonPromo + diskonMember;
    
    }
}
