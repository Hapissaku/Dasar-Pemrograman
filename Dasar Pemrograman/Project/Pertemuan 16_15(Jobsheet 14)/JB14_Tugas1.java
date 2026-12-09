import java.util.Scanner;
public class JB14_Tugas1 {

    static int hitungGanjilRekursif(int n) {
        if (n == 1) {
            return 1;
        } else {
            return ((2 * n) - 1) + hitungGanjilRekursif(n - 1);
        }
    }

    static void cetakDeretRekursif(int n) {
        if (n == 1) {
            System.out.print("1");
        } else {
            cetakDeretRekursif(n - 1);
            System.out.print(" + " + ((2 * n) - 1));
        }
    }

    static int hitungGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int ganjil = (2 * i) - 1;
            total += ganjil;
            System.out.print(ganjil);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        System.out.print(" = ");
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("Rekursif:");
        cetakDeretRekursif(n);
        System.out.println(" = " + hitungGanjilRekursif(n));

        System.out.println("Iteratif:");
        System.out.println(hitungGanjilIteratif(n));

        sc.close();
    }
}