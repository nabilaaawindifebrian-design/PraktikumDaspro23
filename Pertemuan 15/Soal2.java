import java.util.Scanner;
public class Soal2 {

    static int cariJamTerbanyak(int[] jamKerja) {
        int max = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > max) {
                max = jamKerja[i];
            }
        }
        return max;
    }
    static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jml, i, j, total, terbanyak, hariMax;
        String status;

        System.out.print("Masukkan jumlah pegawai: ");
        jml = sc.nextInt();

        sc.nextLine();   

        String[] nama = new String[jml];
        int[][] jam = new int[jml][5];
        int[] totalHari = new int[5];

        for (i = 0; i < jml; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();
            for (j = 0; j < 5; j++) {
                System.out.print("  Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();
                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("  Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }
                totalHari[j] = totalHari[j] + jam[i][j];
            }
            sc.nextLine();
        }
        System.out.println("=== Rekap Per Pegawai ===");
        for (i = 0; i < jml; i++) {
            total = 0;
            for (j = 0; j < 5; j++) {
                total = total + jam[i][j];
            }
            terbanyak = cariJamTerbanyak(jam[i]);
            status = tentukanStatusLembur(total);
            System.out.println(nama[i] + " | total " + total + " jam | terbanyak " + terbanyak + " jam | " + status);
        }
        System.out.println("=== Total Jam Kerja Tiap Hari ===");
        hariMax = 0;
        for (j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalHari[j] + " jam");
            if (totalHari[j] > totalHari[hariMax]) {
                hariMax = j;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari ke-" + (hariMax + 1)  + " (" + totalHari[hariMax] + " jam)");
    }
}