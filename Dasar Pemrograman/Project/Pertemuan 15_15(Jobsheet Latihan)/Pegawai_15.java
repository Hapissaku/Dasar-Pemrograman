import java.util.Scanner;

public class Pegawai_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("  Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("  Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP JAM KERJA PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " -> Total: " + totalJam + 
                    " jam | Terbanyak: " + jamTerbanyak + 
                    " jam | Status: " + statusLembur);
        }

        System.out.println("\n=== REKAP TOTAL JAM KERJA PER HARI ===");
        int maxTotalHari = -1;
        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++) {
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari + " jam");

            if (totalPerHari > maxTotalHari) {
                maxTotalHari = totalPerHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi adalah Hari " + hariTertinggi + " (" + maxTotalHari + " jam)");

        sc.close();
    }

    public static int cariJamTerbanyak(int[] jamSatuPegawai) {
        int max = jamSatuPegawai[0];
        for (int i = 1; i < jamSatuPegawai.length; i++) {
            if (jamSatuPegawai[i] > max) {
                max = jamSatuPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJamKerja) {
        if (totalJamKerja > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}