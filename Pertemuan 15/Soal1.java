import java.util.Scanner;
public class Soal1 {
    static double hitungRataRata(int[] hasilUji, int gagal) {

        int total = 0;
        double rata = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            total = total + hasilUji[i]; 
        }
        int jumlahBerhasil = hasilUji.length - gagal;
        if (jumlahBerhasil > 0) {
            rata = (double) total / jumlahBerhasil;
        }
        return rata;
    }
    static String tentukanStatus(double rata) {
        String status;
        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] hasilUji = new int[5];
        int i;
        int gagal = 0;
        double rata;
        String status;

        for (i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextInt();
        }
        for (i = 0; i < 5; i++) {
            if (hasilUji[i] == 0) {
                gagal = gagal + 1;
            }
        }
        rata = hitungRataRata(hasilUji, gagal);
        status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal   : " + gagal);
        System.out.println("Rata-rata uji berhasil: " + rata + " Mbps");
        System.out.println("Status             : " + status);
    }
}