import java.util.Scanner;

public class Soal3 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return na;
    }
    static String tentukanStatus(double na) {
        String status;

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, status, lagi;
        double kuis, uts, uas, tugas, totalTugas, rataTugas, na;
        int i;
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        do {
            System.out.print("Nama mahasiswa: ");
            nama = sc.nextLine();

            System.out.print("Nilai Kuis: ");
            kuis = sc.nextDouble();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();
            }

            System.out.print("Nilai UTS: ");
            uts = sc.nextDouble();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();
            }

            System.out.print("Nilai UAS: ");
            uas = sc.nextDouble();
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();
            }

            totalTugas = 0;
            for (i = 1; i <= 5; i++) {
                System.out.print("Nilai Tugas ke-" + i + ": ");
                tugas = sc.nextDouble();
                while (tugas < 0 || tugas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    System.out.print("Nilai Tugas ke-" + i + ": ");
                    tugas = sc.nextDouble();
                }
                totalTugas = totalTugas + tugas;
            }
            rataTugas = totalTugas / 5;

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            System.out.println(nama + " | NA = " + na + " | " + status);

            jumlahMhs = jumlahMhs + 1;
            if (status.equals("LULUS")) {
                jumlahLulus = jumlahLulus + 1;
            } else {
                jumlahTidakLulus = jumlahTidakLulus + 1;
            }

            sc.nextLine();
            
            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== Rekap Kelas ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }
}