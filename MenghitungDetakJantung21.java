import java.util.Scanner;

public class MenghitungDetakJantung21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            // Deklarasi Variabel
            int usia, hrSaatLatihan, mhr;
            double persenMHR;
            String kategori = "", saran = "";

            // Validasi Input 
        do {
            System.out.println("\n ====Input Detak Jantung ====");
            System.out.print("Masukkan usia (10-100 tahun): ");
            usia = sc.nextInt();
            System.out.print("Masukkan HR saat latihan (denyut/menit, positif): ");
            hrSaatLatihan = sc.nextInt();

           // Untuk Menampilkan Input Yang Tidak Valid
            if (usia < 10 || usia > 100 || hrSaatLatihan <= 0) {
                System.out.println("Input tidak valid. Mohon masukkan usia antara 10-100 dan HR positif.");
            }
        
            // Kondisi WHILE yang menutup DO. 
            } while (usia < 10 || usia > 100 || hrSaatLatihan <= 0); // TIDAK ADA TITIK KOMA ATAU BLOK KODE {} SETELAH 'while'

            // 1. Hitung MHR dan %MHR
            mhr = 220 - usia;
            persenMHR = ((double) hrSaatLatihan / mhr) * 100;

            // 2. Struktur Kondisional 
            if (persenMHR < 50) { // < 50%
                kategori = "Sangat ringan";
                saran = "Pemanasan, manfaat minimal.";
            } else if (persenMHR <= 59) { // 50% - 59%
                kategori = "Ringan";
                saran = "Peningkatan dasar kebugaran.";
            } else if (persenMHR <= 69) { // 60% - 69%
                kategori = "Sedang";
                saran = "Zona aerobik nyaman.";
            } else if (persenMHR <= 85) { // 70% - 85%
                kategori = "Kuat";
                saran = "Meningkatkan kapasitas kardiorespirasi.";
            } else { // > 85%
                kategori = "Sangat berat";
                saran = "Berisiko bagi pemula, batasi durasi.";
            }

            // 3.  Output
            System.out.println("\n======= Hasil Evaluasi Detak Jantung ======");
            System.out.println("Detak Jantung Maksimal (MHR): " + mhr + " denyut/menit");
            // Menggunakan printf untuk membulatkan %MHR ke bilangan bulat terdekat
            System.out.printf("Persentase MHR (%%MHR): %.0f%%\n", persenMHR);
            System.out.println("Kategori Intensitas: " + kategori);
            System.out.println("Saran: " + saran);

            sc.close();
        }
    }