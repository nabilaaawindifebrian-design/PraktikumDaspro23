import java.util.Scanner;
public class tugasMandiriSurvei23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];
        double totalKeseluruhan = 0;

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
                totalKeseluruhan += survei[i][j];
            }
        }
        System.out.println("Rata-rata setiap responden:");
        
        for (int i = 0; i < survei.length; i++) {
            double total = 0;

            for (int j = 0; j < survei[i].length; j++) {
                total += survei[i][j];
            }
            System.out.println("Responden ke-"+(i+1)+": "+ total / survei[i].length);
        }
        System.out.println("Rata-rata setiap pertanyaan:");

        for (int j = 0; j < survei[0].length; j++) {
            double total = 0;

            for (int i = 0; i < survei.length; i++) {
                total += survei[i][j];
            }

            System.out.println("Pertanyaan ke-"+(j+1)+": "+ total / survei.length);
        }
        System.out.println("Rata-rata keseluruhan: "+ totalKeseluruhan / (survei.length * survei[0].length));
    }
}