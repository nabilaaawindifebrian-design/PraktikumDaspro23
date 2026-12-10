import java.util.Scanner;
public class BankSampah23 {
    static Scanner sc = new Scanner(System.in);
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total = total + setoran[i];
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();
        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        System.out.println("Total setoran seluruh nasabah: " + totalSetoran(setoran) + " kg");
        System.out.println("=== Saldo Nasabah (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        int idx = nasabahTerbanyak(setoran);
        System.out.println("Nasabah dengan setoran terbanyak: nasabah ke-" + (idx + 1) + " (" + setoran[idx] + " kg)");

    }
}
