import java.util.Scanner;

public class BankSampah15 {

    // Input Setoran
    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    // Tampil Setorran
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DAFTAR SETORAN SAMPAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    // Total Setoran
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    // Hitung Saldo
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    // Nasabah Terbanyak
    static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

    // Function main=
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        // Input setoran
        double[] dataSetoran = inputSetoran(n, sc);

        // Tampilkan Setoran
        tampilSetoran(dataSetoran);

        // Hitung dan tampilkan total setoran
        double total = totalSetoran(dataSetoran);
        System.out.println("\nTotal seluruh setoran sampah : " + total + " kg");

        // Hitung dan tampilkan saldo setiap nasabah (harga Rp3.000/kg)
        System.out.println("\n=== SALDO SETIAP NASABAH ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d : Rp%.0f\n", (i + 1), saldo);
        }

        // Cari dan tampilkan nasabah dengan setoran terbanyak
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\nNasabah dengan setoran terbanyak: Nasabah ke-" + (idxTerbanyak + 1)
                + " (" + dataSetoran[idxTerbanyak] + " kg)");

        sc.close();
    }
}