import java.util.Scanner;
public class RekapLaundry23 {
    static Scanner sc = new Scanner(System.in);
    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat hari " + (j+1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilData(int[][] data, String[] layanan) {
        System.out.printf("%-15s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-8s", "Hari ke-" +(j+1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }
    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan cucian terbanyak: " + layanan[idxMax]  + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari = totalHari + data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }
    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
            totalPendapatan = totalPendapatan + pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        sc.nextLine();
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg layanan ke-" + (i + 1) + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(data, layanan);

        System.out.println("=== Rekap Berat Cucian (kg) ===");
        tampilData(data, layanan);
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        System.out.println();
        layananTertinggi(data, layanan);
        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke- " + (idxHari + 1));
        System.out.println();
        hitungPendapatan(data, layanan, harga);
    }
}