import java.util.Scanner;

public class TugasLatihan_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];
        double totalKeseluruhan = 0;

        System.out.println("=== INPUT DATA SURVEI (Skala 1-5) ===");
        for (int i = 0; i < survei.length; i++) { 
            System.out.println("Responden ke-" + (i + 1) + ":");
            for (int j = 0; j < survei[i].length; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + ": ");
                    nilai = sc.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Input tidak valid. Masukkan angka 1 sampai 5.");
                    }
                } while (nilai < 1 || nilai > 5);

                survei[i][j] = nilai;
                totalKeseluruhan += nilai;
            }
        }

        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            double rataResponden = totalResponden / survei[i].length;
            System.out.printf("Responden ke-%d: %.2f\n", (i + 1), rataResponden);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            double rataPertanyaan = totalPertanyaan / survei.length;
            System.out.printf("Pertanyaan ke-%d: %.2f\n", (j + 1), rataPertanyaan);
        }

        double rataKeseluruhan = totalKeseluruhan / (survei.length * survei[0].length);
        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata keseluruhan: %.2f\n", rataKeseluruhan);

        sc.close();
    }
}

