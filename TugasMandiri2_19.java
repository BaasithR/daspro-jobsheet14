import java.util.Scanner;

public class TugasMandiri2_19 {
    // Fungsi rekursif: harga akhir setelah diskon bertingkat 10% sebanyak 'tahap' kali.
    // Harga tiap tahap dicetak saat fungsi kembali dari pemanggilan sebelumnya,
    // sehingga urutan cetaknya Tahap 1, 2, 3, dst.
    static double hitungHargaAkhir(double harga, int tahap) {
        if (tahap == 0) {
            return harga; // base case: belum ada diskon
        } else {
            double hargaSebelumnya = hitungHargaAkhir(harga, tahap - 1);
            double hargaSekarang = hargaSebelumnya * 0.9; // diskon 10%
            System.out.printf("Tahap diskon ke-%d : Rp%,.2f%n", tahap, hargaSekarang);
            return hargaSekarang;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahap diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        System.out.printf("Harga awal         : Rp%,.2f%n", hargaAwal);
        double hargaAkhir = hitungHargaAkhir(hargaAwal, tahap);
        System.out.println("---------------------------------");
        System.out.printf("Harga akhir        : Rp%,.2f%n", hargaAkhir);
    }
}