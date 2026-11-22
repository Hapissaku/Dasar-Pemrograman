import java.util.Scanner;

public class Contoh2Modif_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kota = {"Tokyo", "Osaka", "Sapporo", "Fukuoka", "Naha"};
        double[][] suhu = new double[5][7];

        for (int i = 0; i < suhu.length; i++) {
            System.out.println("=== Input Suhu Kota " + kota[i] + " ===");
            for (int j = 0; j < suhu[i].length; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                suhu[i][j] = input.nextDouble();
            }
            System.out.println();
        }

        System.out.printf("%-12s", "Kota");
        for (int j = 0; j < 7; j++) {
            System.out.printf("%-9s", "Hari " + (j + 1));
        }
        System.out.println("\n---------------------------------------------------------------------------");

        for (int i = 0; i < suhu.length; i++) {
            System.out.printf("%-12s", kota[i]);
            for (int j = 0; j < suhu[i].length; j++) {
                System.out.printf("%-9.1f", suhu[i][j]);
            }
            System.out.println();
        }

        double min = suhu[0][0];
        double max = suhu[0][0];
        int kotaMin = 0, hariMin = 0;
        int kotaMax = 0, hariMax = 0;

        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {
                if (suhu[i][j] < min) {
                    min = suhu[i][j];
                    kotaMin = i;
                    hariMin = j;
                }
                if (suhu[i][j] > max) {
                    max = suhu[i][j];
                    kotaMax = i;
                    hariMax = j;
                }
            }
        }

        System.out.println("\nSuhu terendah  : " + min + "°C di kota " + kota[kotaMin] + " pada hari ke-" + (hariMin + 1));
        System.out.println("Suhu tertinggi : " + max + "°C di kota " + kota[kotaMax] + " pada hari ke-" + (hariMax + 1));

        input.close();
    }
}

