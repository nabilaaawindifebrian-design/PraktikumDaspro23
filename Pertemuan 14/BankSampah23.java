import java.util.Scanner;
public class BankSampah23 {
    static Scanner sc = new Scanner(System.in);
    }
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    public static void main(String[] args) {

    }

