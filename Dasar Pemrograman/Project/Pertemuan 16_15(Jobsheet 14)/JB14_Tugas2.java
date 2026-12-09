import java.util.Scanner;
public class JB14_Tugas2 {
    static double hitungDiskon(double harga, int tahap, int totalTahap) {
        if (tahap > totalTahap) {
            return harga;
        } else {
            double hargaSetelahDiskon = harga - (harga * 0.10);
            System.out.printf("Harga Setelah Diskon Tahap %d: Rp%.2f\n", tahap, hargaSetelahDiskon);
            return hitungDiskon(hargaSetelahDiskon, tahap + 1, totalTahap);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Harga Awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan Jumlah Tahapan Diskon: ");
        int jumlahTahap = sc.nextInt();

        double hargaAkhir = hitungDiskon(hargaAwal, 1, jumlahTahap);
        System.out.printf("Harga Akhir: Rp%.2f\n", hargaAkhir);

        sc.close();
    }
}

