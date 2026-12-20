import java.util.Scanner;

public class TugasMandiri1_19 {
    // Rekursif: jumlah N bilangan ganjil pertama (1 + 3 + 5 + ...)
    static int jumlahGanjilRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + jumlahGanjilRekursif(n - 1);
        }
    }

    // Iteratif: jumlah N bilangan ganjil pertama
    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + (2 * i - 1);
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        // mencetak deret bilangan ganjil
        System.out.print("Deret: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i - 1);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        System.out.println();

        int hasilRekursif = jumlahGanjilRekursif(n);
        int hasilIteratif = jumlahGanjilIteratif(n);

        System.out.println("Total (rekursif) : " + hasilRekursif);
        System.out.println("Total (iteratif) : " + hasilIteratif);

        if (hasilRekursif == hasilIteratif) {
            System.out.println("Kesimpulan: hasil kedua fungsi SAMA.");
        } else {
            System.out.println("Kesimpulan: hasil kedua fungsi BERBEDA.");
        }
    }
}