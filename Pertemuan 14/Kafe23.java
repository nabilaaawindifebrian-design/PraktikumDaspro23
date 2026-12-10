import java.util.Scanner;
public class Kafe23 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan);
        System.out.println("Menu Restoran:");
        System.out.println("1. Nasi Goreng - Rp15000");
        System.out.println("2. Mie Goreng - Rp20000");
        System.out.println("3. Ayam Bakar - Rp22000");
        System.out.println("4. Es Teh - Rp12000");
        System.out.println("5. Es Jeruk - Rp10000");
        System.out.println("6. Jus Alpukat - Rp18000");
    }


    public static int hitungTotalHarga23(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu -1]*banyakItem;

        return hargaTotal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Andi", true);
        
        System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();
        int totalBayar = hitungTotalHarga23(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan Anda: Rp " +totalBayar);
    }
}