public class PengunjungCafe23 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total = total + h;
        }
        return total;
    }
    public static void main(String[] args) {
        int total1 = hitungTotalBelanja(15000);
        System.out.println("Total belanja : Rp" + total1);
        int total3 = hitungTotalBelanja(15000, 20000, 22000);
        System.out.println("Total belanja : Rp" + total3);
        int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);
        System.out.println("Total belanja : Rp" + total5);
    }
}
