import java.util.Scanner;

public class NilaiMhs15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.println("\n--- Input Data Mahasiswa ke-" + (jumlahMahasiswa + 1) + " ---");
            System.out.print("Nama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis");
            double uts = inputNilaiValid(sc, "Nilai UTS");
            double uas = inputNilaiValid(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(sc, "Nilai Tugas ke-" + i);
            }
            double rataTugas = totalTugas / 5.0;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.printf("Hasil -> Nama: %s | Nilai Akhir: %.2f | Status: %s\n", nama, nilaiAkhir, status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("\nTambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAPITULASI NILAI KELAS ===");
        System.out.println("Jumlah Mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus       : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus : " + jumlahTidakLulus);

        sc.close();
    }

    public static double inputNilaiValid(Scanner sc, String keterangan) {
        double nilai;
        while (true) {
            System.out.print(keterangan + " (0-100): ");
            nilai = sc.nextDouble();
            sc.nextLine();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid! Harus berada di rentang 0-100. Ulangi!");
        }
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }
        
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}