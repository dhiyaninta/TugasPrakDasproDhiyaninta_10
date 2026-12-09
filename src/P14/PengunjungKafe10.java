package P14;

public class PengunjungKafe10 {
    public static void daftarPengunjung(int nomeaja, String... namaPengunjung){
        System.out.println("Nomor Meja: " + nomeaja);
        System.out.println("Daftar nama pengunjung: ");
        for (String nama : namaPengunjung){
            System.out.println("- "+ nama);
        } 
        
    }
    public static int hitungTotalBelanja(int...harga){
       int total = 0;
       for (int nilai: harga){
        total += nilai;
       }
        
        return total; 
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "GalihS");
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(4, tamu);
        System.out.println("Total argumen 1: "+ hitungTotalBelanja(15000));
        System.out.println("Total argumen 3: "+ hitungTotalBelanja(15000, 2000, 3000));
        System.out.println("Total argumen 5: "+ hitungTotalBelanja(15000, 3000, 5000, 7000, 10000));
        
    }
}
