# JOBSHEET 14 - FUNGSI REKURSIF

**Identitas Mahasiswa:**
* **Nama:** Mochamad Razan Al Baasith
* **NIM:** 264107020145
* **Kelas / No. Presensi:** TI-1D / 19

---

## 1: TUJUAN PRAKTIKUM

1. Mahasiswa memahami konsep fungsi rekursif
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program

---

## 2: Praktikum

### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

#### 2.1.1 Kode Program Java
```java
// Fungsi Rekursif
public class Percobaan1 {
    static int faktorialRekursif (int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }
    static int faktorialIteratif (int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }
    
    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}

```

#### 2.1.2 Hasil Running / Screenshot Output

![Output Percobaan 1](<Output Percobaan 1.png>)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian Base Case dan Recursion
Call pada fungsi faktorialRekursif() serta jelaskan kegunaan masing-masing.
  * **Jawab:**

Fungsi rekursif adalah fungsi yang di dalam badannya memanggil dirinya sendiri, dengan tujuan memecah suatu masalah menjadi masalah yang lebih kecil dan serupa sampai mencapai kondisi berhenti.

Pada fungsi `faktorialRekursif()`:

- **Base Case**: `if (n == 0) { return (1); }`
  Kegunaannya sebagai kondisi berhenti. Saat n sama dengan 0, fungsi langsung mengembalikan nilai 1 tanpa memanggil dirinya lagi, sehingga rangkaian pemanggilan berakhir dan tidak terjadi pemanggilan tanpa henti (StackOverflowError).
- **Recursion Call**: `return (n * faktorialRekursif(n - 1));`
  Kegunaannya untuk memanggil fungsi itu sendiri dengan nilai n yang diperkecil satu (n - 1), sehingga permasalahan semakin sederhana dan lama-kelamaan mencapai base case. Hasil pemanggilan tersebut kemudian dikalikan dengan n untuk membentuk nilai faktorial.

* **Pertanyaan 2:** Jalankan program dengan nilai n = 0, 1, dan 5. Bandingkan hasil dari fungsi faktorialRekursif() dan faktorialIteratif(). Jelaskan perbedaan alur eksekusi kedua fungsi
tersebut.
  * **Jawab:**

Agar ketiga nilai bisa diuji sekaligus, fungsi `main` diubah menjadi:

```java
public static void main(String[] args) {
    int[] uji = {0, 1, 5};
    for (int n : uji) {
        System.out.println("n = " + n);
        System.out.println("  Rekursif : " + faktorialRekursif(n));
        System.out.println("  Iteratif : " + faktorialIteratif(n));
    }
}
```

Hasil:

| n | faktorialRekursif(n) | faktorialIteratif(n) |
|---|---|---|
| 0 | 1 | 1 |
| 1 | 1 | 1 |
| 5 | 120 | 120 |

Hasil kedua fungsi **sama**. Perbedaannya ada pada alur eksekusinya:

- **Rekursif**: fungsi memanggil dirinya sendiri berulang kali. Pemanggilan menumpuk di *call stack* (fase ekspansi) sampai base case `n == 0` tercapai, lalu hasilnya dihitung mundur sambil kembali ke pemanggil sebelumnya (fase substitusi). Untuk n = 0, base case langsung dipenuhi sehingga langsung mengembalikan 1.
- **Iteratif**: fungsi hanya dipanggil sekali dan memakai perulangan `for` dengan variabel `faktor` yang diperbarui di setiap putaran (n × (n-1) × ... × 1), tanpa tumpukan pemanggilan. Untuk n = 0, kondisi `i >= 1` sudah salah sejak awal sehingga perulangan tidak dijalankan dan nilai awal `faktor = 1` yang dikembalikan.

* **Pertanyaan 3:** Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari
pemanggilan faktorialRekursif(4). Kemudian jalankan program untuk memeriksa hasilnya.
  * **Jawab:**

**Fase ekspansi** (pemanggilan fungsi menumpuk sampai base case):

```
faktorialRekursif(4) = 4 * faktorialRekursif(3)
                     = 4 * (3 * faktorialRekursif(2))
                     = 4 * (3 * (2 * faktorialRekursif(1)))
                     = 4 * (3 * (2 * (1 * faktorialRekursif(0))))
                     = 4 * (3 * (2 * (1 * 1)))        <- base case: faktorialRekursif(0) = 1
```

**Fase substitusi** (nilai dikembalikan dan dihitung mundur):

```
faktorialRekursif(1) = 1 * 1 = 1
faktorialRekursif(2) = 2 * 1 = 2
faktorialRekursif(3) = 3 * 2 = 6
faktorialRekursif(4) = 4 * 6 = 24
```

Setelah program dijalankan dengan `System.out.println(faktorialRekursif(4));`, keluarannya adalah **24**, sesuai dengan hasil trace.

* **Pertanyaan 4:**  Ubah Recursion Call dari faktorialRekursif(n-1) menjadi faktorialRekursif(n+1), lalu jalankan program dengan n = 5. Jelaskan mengapa terjadi StackOverflowError dan perbaiki kode program tersebut.
  * **Jawab:**

Kode yang diubah:

```java
return (n * faktorialRekursif(n + 1));
```

Saat dijalankan dengan n = 5, muncul error:

```
Exception in thread "main" java.lang.StackOverflowError
```

**Penyebab:** nilai n justru bertambah di setiap pemanggilan (5, 6, 7, 8, ...), sehingga tidak pernah mencapai base case `n == 0`. Fungsi terus memanggil dirinya tanpa henti, tumpukan pemanggilan (*call stack*) di memori akhirnya penuh dan terjadilah `StackOverflowError`.

**Perbaikan:** Recursion Call dikembalikan agar nilai n semakin kecil menuju base case:

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialRekursif(n - 1));
    }
}
```

Dengan perbaikan ini, `faktorialRekursif(5)` kembali menghasilkan 120.



### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

#### 2.2.1 Kode Program
```java
import java.util.Scanner;

public class Percobaan2 {
    static int hitungPangkat (int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println(hitungPangkat(bilangan, pangkat));
    }

}


```

#### 2.2.2 Hasil Running

![Output Percobaan 2](<Output Percobaan 2.png>)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Pada Percobaan2, jelaskan kapan pemanggilan fungsi rekursif hitungPangkat()
berhenti. Tunjukkan bagian Base Case dan Recursion Call pada fungsi tersebut.
  * **Jawab:**

Pemanggilan fungsi `hitungPangkat()` berhenti ketika nilai `y` (pangkat) sudah sama dengan 0.

- **Base Case**: `if (y == 0) { return (1); }` — setiap bilangan yang dipangkatkan 0 bernilai 1, sehingga fungsi berhenti memanggil dirinya.
- **Recursion Call**: `return (x * hitungPangkat(x, y - 1));` — bilangan `x` dikalikan dengan hasil pemangkatan yang pangkatnya dikurangi satu, terus berulang sampai `y` menjadi 0.

  
* **Pertanyaan 2:** Prediksi hasil pemanggilan hitungPangkat(5,0) dan hitungPangkat(0,5), kemudian
jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.
  * **Jawab:**

**Prediksi:**

- `hitungPangkat(5,0)` = **1**, karena y = 0 sehingga langsung masuk base case.
- `hitungPangkat(0,5)` = 0 × 0 × 0 × 0 × 0 × 1 = **0**.

**Hasil setelah dijalankan:** keluaran program 1 untuk (5, 0) dan 0 untuk (0, 5), sesuai dengan prediksi.

**Penjelasan:** pada (5,0) tidak ada pemanggilan rekursif sama sekali karena base case langsung terpenuhi. Pada (0,5), fungsi memanggil dirinya sampai y = 0 dan semua faktor `x` bernilai 0, sehingga hasil perkaliannya 0 (0 × 1 = 0).


* **Pertanyaan 3:** Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: hitungPangkat(2,5) dicetak 2x2x2x2x2x1 = 32.
  * **Jawab:**

Ditambahkan fungsi rekursif `cetakDeret()` yang mencetak `x` sebanyak `y` kali lalu diakhiri dengan angka 1 (hasil base case), kemudian di `main` hasilnya dicetak setelah tanda sama dengan.

```java
import java.util.Scanner;

public class Percobaan2Q3 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    // mencetak deret perhitungan pangkat, misal 2x2x2x2x2x1
    static void cetakDeret(int x, int y) {
        if (y == 0) {
            System.out.print("1");
        } else {
            System.out.print(x + "x");
            cetakDeret(x, y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.print("Deret perhitungan: ");
        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitungPangkat(bilangan, pangkat));
    }
}
```

Contoh keluaran untuk bilangan 2 dan pangkat 5:

```
Bilangan yang dihitung: 2
Pangkat: 5
Deret perhitungan: 2x2x2x2x2x1 = 32
```


* **Pertanyaan 4:** Buatlah fungsi hitungPangkatIteratif() sebagai pembanding. Uji kedua fungsi
menggunakan input yang sama dan bandingkan hasilnya
  * **Jawab:**

```java
import java.util.Scanner;

public class Percobaan2Q4 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    // pembanding: versi iteratif (memakai perulangan)
    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println("Hasil rekursif: " + hitungPangkat(bilangan, pangkat));
        System.out.println("Hasil iteratif: " + hitungPangkatIteratif(bilangan, pangkat));
    }
}
```

Pengujian dengan input yang sama:

| Bilangan | Pangkat | hitungPangkat() (rekursif) | hitungPangkatIteratif() |
|---|---|---|---|
| 2 | 5 | 32 | 32 |
| 3 | 4 | 81 | 81 |
| 2 | 10 | 1024 | 1024 |
| 5 | 0 | 1 | 1 |

Hasil kedua fungsi **sama**. Bedanya, versi rekursif memanggil dirinya sendiri sampai y = 0, sedangkan versi iteratif menggunakan perulangan `for` yang mengalikan `hasil` dengan `x` sebanyak `y` kali.


---

### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

#### 2.3.1 Kode Program Java
 ```java
import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.print(hitungLaba(saldoAwal, tahun));
    }
}

```
#### 2.3.2 Hasil Running

![Output Percobaan 3](<Output Percobaan 3.png>)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Pada Percobaan3, tunjukkan bagian Base Case dan Recursion Call pada fungsi hitungLaba() serta jelaskan kegunaan masing-masing.
  * **Jawab:**

- **Base Case**: `if (tahun == 0) { return (saldo); }`
  Kegunaannya sebagai kondisi berhenti. Jika lama investasi sudah 0 tahun, saldo yang dikembalikan adalah saldo awal itu sendiri (belum ada laba yang bertambah).
- **Recursion Call**: `return (1.11 * hitungLaba(saldo, tahun - 1));`
  Kegunaannya untuk menghitung saldo tahun ini, yaitu saldo tahun sebelumnya dikali 1,11 (saldo + laba 11%). Fungsi memanggil dirinya dengan `tahun - 1` sampai mencapai base case.

* **Pertanyaan 2:** Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan hitungLaba(100000,3), kemudian jalankan program untuk memeriksa hasilnya
  * **Jawab:**

**Fase ekspansi:**

```
hitungLaba(100000, 3) = 1.11 * hitungLaba(100000, 2)
                      = 1.11 * (1.11 * hitungLaba(100000, 1))
                      = 1.11 * (1.11 * (1.11 * hitungLaba(100000, 0)))
                      = 1.11 * (1.11 * (1.11 * 100000))     <- base case: tahun == 0
```

**Fase substitusi:**

```
hitungLaba(100000, 1) = 1.11 * 100000 = 111000
hitungLaba(100000, 2) = 1.11 * 111000 = 123210
hitungLaba(100000, 3) = 1.11 * 123210 = 136763.1
```

Saat program dijalankan dengan saldo awal 100000 dan lama investasi 3 tahun, keluarannya adalah `136763.10000000003`. Nilai ini sama dengan hasil trace (136763,1); angka `...0003` di belakang muncul karena tipe data `double` menyimpan pecahan desimal secara pendekatan (pembulatan bilangan biner).

* **Pertanyaan 3:** Prediksi hasil pemanggilan hitungLaba(100000,0) dan hitungLaba(100000,1), kemudian
buktikan dengan menjalankan program.
  * **Jawab:**

**Prediksi:**

- `hitungLaba(100000, 0)` = **100000.0**, karena tahun = 0 langsung base case dan mengembalikan saldo awal.
- `hitungLaba(100000, 1)` = 1.11 × 100000 = **111000.0**.

**Bukti setelah dijalankan:**

```
Jumlah saldo awal: 100000
Lamanya investasi (tahun): 0
Jumlah saldo setelah 0 tahun: 100000.0
```

```
Jumlah saldo awal: 100000
Lamanya investasi (tahun): 1
Jumlah saldo setelah 1 tahun: 111000.00000000001
```

Hasilnya sesuai prediksi. Untuk 1 tahun, nilai yang tampil `111000.00000000001` (bukan tepat 111000.0) akibat sifat pendekatan bilangan desimal pada tipe `double`, tetapi nilainya tetap setara dengan 111000.

* **Pertanyaan 4:** Modifikasi fungsi hitungLaba() agar persentase laba menjadi parameter tambahan. Uji
program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi
3 tahun. Bandingkan hasilnya.
  * **Jawab:**

Persentase laba dijadikan parameter ketiga (`double persen`). Faktor pengalinya menjadi `(1 + persen / 100)`.

```java
import java.util.Scanner;

public class Percobaan3Q4 {
    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        tahun = sc.nextInt();

        System.out.println("Saldo setelah " + tahun + " tahun dengan laba 5%  : " + hitungLaba(saldoAwal, tahun, 5));
        System.out.println("Saldo setelah " + tahun + " tahun dengan laba 10% : " + hitungLaba(saldoAwal, tahun, 10));
    }
}
```

Hasil pengujian dengan saldo awal Rp100.000 dan lama investasi 3 tahun:

| Persentase laba | Saldo setelah 3 tahun |
|---|---|
| 5% | 115762.5 |
| 10% | 133100.00000000003 (≈ 133100) |

**Perbandingan:** dengan laba 10% saldo akhir lebih besar sekitar Rp17.337,5 dibandingkan laba 5% (133.100 − 115.762,5). Selisihnya makin besar seiring bertambahnya tahun karena laba dihitung berbunga-berbunga (laba tahun berikutnya dihitung dari saldo yang sudah bertambah).


---


## 3: TUGAS MANDIRI
1. Buatlah program yang mengimplementasikan fungsi rekursif dan fungsi iteratif untuk
menghitung dan mencetak total N bilangan dengan ketentuan berikut:
§ Nomor absen ganjil: penjumlahan N bilangan ganjil pertama (1 + 3 + 5 + 7 + …).
§ Nomor absen genap: penjumlahan N bilangan genap pertama (2 + 4 + 6 + 8 + …).
Bandingkan hasil perhitungan kedua fungsi tersebut. 

* **Jawab:** 
### Kode Program Percobaan 1: No. Absen Ganjil (19)
```java
import java.util.Scanner;

public class TugasMandiri1_19 {
    // Rekursif
    static int jumlahGanjilRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + jumlahGanjilRekursif(n - 1);
        }
    }

    // Iteratif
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
```

**Penjelasan:** kedua fungsi menghitung jumlah N bilangan ganjil pertama. Fungsi rekursif `jumlahGanjilRekursif(n)` memakai base case `n == 0` (mengembalikan 0) dan recursion call `(2 * n - 1) + jumlahGanjilRekursif(n - 1)`, sedangkan fungsi iteratif memakai perulangan `for` yang menambahkan `2 * i - 1` pada setiap putaran. Contoh untuk N = 5: 1 + 3 + 5 + 7 + 9 = 25. Hasil kedua fungsi **sama** (25), sehingga program menampilkan kesimpulan bahwa hasilnya SAMA. (Jumlah N bilangan ganjil pertama selalu bernilai N².)

### Hasil Running Program 

![Output Tugas Mandiri 1](<Output Tugas 1.png>)

---

2. Sebuah toko memberikan diskon bertingkat sebesar 10% pada setiap tahap dari harga
barang setelah diskon sebelumnya. Buatlah program menggunakan fungsi rekursif untuk
menghitung harga akhir barang dengan input harga awal dan jumlah tahapan diskon.
Tampilkan harga barang pada setiap tahapan diskon beserta harga akhirnya.

* **Jawab:** 
### Kode Program Percobaan 2
```java
import java.util.Scanner;

public class TugasMandiri2_19 {
    static double hitungHargaAkhir(double harga, int tahap) {
        if (tahap == 0) {
            return harga; 
        } else {
            double hargaSebelumnya = hitungHargaAkhir(harga, tahap - 1);
            double hargaSekarang = hargaSebelumnya * 0.9; 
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
```

**Penjelasan:** fungsi rekursif `hitungHargaAkhir(harga, tahap)` memiliki base case `tahap == 0` yang mengembalikan harga apa adanya. Pada recursion call, fungsi lebih dulu menghitung harga tahap sebelumnya, mengalikannya dengan 0,9 (diskon 10%), mencetak harga tahap tersebut, lalu mengembalikannya. Karena pencetakan dilakukan setelah pemanggilan rekursif selesai, harga tampil berurutan dari tahap 1 sampai tahap terakhir. Contoh dengan harga awal Rp100.000 dan 4 tahap diskon:

```
Harga awal         : Rp100,000.00
Tahap diskon ke-1 : Rp90,000.00
Tahap diskon ke-2 : Rp81,000.00
Tahap diskon ke-3 : Rp72,900.00
Tahap diskon ke-4 : Rp65,610.00
---------------------------------
Harga akhir        : Rp65,610.00
```
### Hasil Running Program

![Output Tugas Mandiri 2](<Output Tugas 2.png>)

---
