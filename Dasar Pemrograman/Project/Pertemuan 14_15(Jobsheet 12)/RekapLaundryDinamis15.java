import java.util.Scanner;

public class RekapLaundryDinamis15 {

    // Modifikasi parameter String[] hari diganti menjadi int jumlahHari
    static void inputDataCucian(int[][] data, String[] layanan, int jumlahHari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan: " + layanan[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Modfikasi parameter String[] hari diganti menjadi int jumlahHari
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\n==================== REKAP BERAT CUCIAN (KG) ====================");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-9s", "Hari " + (j + 1));
        }
        System.out.println("\n----------------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-9d", data[i][j]);
            } 
            System.out.println();
        }
        System.out.println("==================================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    //Modifikasi menyesuaikan judul output dengan jumlahHari dinamis
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        int totalPendapatanSemua = 0;
        System.out.println("\n=== PENDAPATAN SELAMA " + jumlahHari + " HARI ===");
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatanLayanan;
            System.out.printf("%-15s : %d kg x Rp%d = Rp%d\n", layanan[i], beratLayanan, harga[i], pendapatanLayanan);
        }
        System.out.println("Total Pendapatan Keseluruhan : Rp" + totalPendapatanSemua);
    }

    // === Fungsi main dengan input dinamis ===
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Modifikasi input jumlah layanan & hari, serta ukuran array dinamis
        System.out.print("Masukkan jumlah jenis layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine(); // Membersihkan sisa newline di buffer

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        // Input nama dan harga tiap layanan
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("\nData Layanan ke-" + (i + 1));
            System.out.print("  Nama layanan : ");
            layanan[i] = sc.nextLine();
            System.out.print("  Harga per kg : ");
            harga[i] = sc.nextInt();
            sc.nextLine(); // Membersihkan sisa newline
        }

        // Modifikasi penyesuaian argumen & format cetak hari tersibuk
        inputDataCucian(dataCucian, layanan, jumlahHari, sc);
        tampilTabel(dataCucian, layanan, harga, jumlahHari);
        tampilLayananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        tampilPendapatan(dataCucian, layanan, harga, jumlahHari);

        sc.close();
    }
}