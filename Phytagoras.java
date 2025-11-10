import java.util.Scanner;

/**
 * Kelas Phytagoras digunakan untuk menghitung sisi miring segitiga siku-siku
 * berdasarkan nilai alas dan sisi tegak yang dimasukkan oleh pengguna.
 *
 * Rumus yang digunakan:
 * <pre>
 *     sisiMiring = √(alas² + sisiTegak²)
 * </pre>
 *
 * Program ini dibuat dengan memperhatikan prinsip *Intention-Revealing Name*,
 * agar nama variabel dan metode mudah dipahami tanpa perlu membaca komentar tambahan.
 *
 * @author Kayla
 * @version 2.0
 */
public class Phytagoras {

    /**
     * Menghitung sisi miring segitiga siku-siku berdasarkan alas dan sisi tegak.
     *
     * @param alas panjang alas segitiga
     * @param sisiTegak panjang sisi tegak segitiga
     * @return panjang sisi miring segitiga
     */
    public double hitungSisiMiring(double alas, double sisiTegak) {
        return Math.sqrt((alas * alas) + (sisiTegak * sisiTegak));
    }

    /**
     * Menjalankan program utama Phytagoras.
     * Program ini meminta input alas dan sisi tegak dari pengguna,
     * lalu menampilkan hasil perhitungan sisi miring.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Phytagoras kalkulator = new Phytagoras();

        System.out.println("=== Program Perhitungan Phytagoras ===");

        System.out.print("Masukkan panjang alas (cm): ");
        double alas = scanner.nextDouble();

        System.out.print("Masukkan panjang sisi tegak (cm): ");
        double sisiTegak = scanner.nextDouble();

        double sisiMiring = kalkulator.hitungSisiMiring(alas, sisiTegak);

        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Alas       : " + alas + " cm");
        System.out.println("Sisi tegak : " + sisiTegak + " cm");
        System.out.println("Sisi miring: " + sisiMiring + " cm");

        scanner.close();
    }
}
