public class Contoh1Modif_15 {
    public static void main(String[] args) {

        String[] cabang = {"Dieng", "Soehat", "Sengkaling", "Total"};

        int[][] penjualan = {
            {2, 8, 6, 0}, 
            {7, 3, 6, 0}, 
            {4, 6, 5, 0}, 
            {0, 0, 0, 0}  
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                penjualan[i][3] += penjualan[i][j];
            }
        }

        for (int j = 0; j < 3; j++) {
            for (int i = 0; i < 3; i++) {
                penjualan[3][j] += penjualan[i][j];
            }
            penjualan[3][3] += penjualan[3][j];
        }

        System.out.printf("%-18s %-13s %-13s %-13s %-13s%n", 
            "Cabang / Kategori", "Novel", "Komik", "Ensiklopedia", "Total");
        System.out.println("---------------------------------------------------------------------");

        for (int i = 0; i < 4; i++) {
            System.out.printf("%-18s ", cabang[i]);
            for (int j = 0; j < 4; j++) {
                System.out.printf("%-13d ", penjualan[i][j]);
            }
            System.out.println();
        }
    }
}