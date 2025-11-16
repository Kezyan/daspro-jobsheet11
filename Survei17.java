import java.util.Scanner;
public class Survei17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] survey = new int[jumlahResponden][jumlahPertanyaan];
        System.out.println("INPUT NILAI SURVEI (1-5)");
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.println("Nilai pertanyaan " + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
            }
        }
        System.out.println("--- Analisis Data Survei ---");
        int totalData = jumlahResponden * jumlahPertanyaan;
        double totalKeseluruhan = 0;
        for (int i = 0; i < jumlahResponden; i++) {
            double totalPerResponden = 0;
            for (int j = 0; j < jumlahPertanyaan; j++) {
                totalPerResponden += survey[i][j];
            }
            totalKeseluruhan += totalPerResponden;
            double rataRataResponden = totalPerResponden / jumlahPertanyaan;
            System.out.printf("\nRata rata Responden %d: %.2f", (i + 1), rataRataResponden);
        }
        System.out.println("\nRata rata per Pertanyaan");
        for (int j = 0; j < jumlahPertanyaan; j++) {
            double totalPerPertanyaan = 0;
            for (int i = 0; i < jumlahResponden; i++) {
                totalPerPertanyaan += survey[i][j];
            }
            double rataRataPertanyaan = totalPerPertanyaan / jumlahResponden;
            System.out.printf("\nRata rata Pertanyaan %d: %.2f", (j + 1), rataRataPertanyaan);
        }
        System.out.println("\nRata rata Keseluruhan");
        double rataRataKeseluruhan = totalKeseluruhan / totalData;
        System.out.printf("\nRata rata total dari %d data survei: %.2f", totalData, rataRataKeseluruhan);
        sc.close();
    }
}
    

