import java.util.Scanner;

public class MenghitungKomisiPenjualan21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Deklarasi Variabel
        long omzet;
        int rating;
        String sertifikasi;
        double persenKomisiAwal = 0;
        double persenKomisiAkhir = 0;
        long bonusSertifikasi = 0;
        double totalKomisi;
        boolean inputValid;

        System.out.println("====== Penghitungan Komisi Tenaga Penjualan ======");

        // 1. Validasi Semua Input Menggunakan DO-WHILE
        do {
            inputValid = true; // Asumsikan input valid
            
            // Input Omzet (Rp >= 0)
            System.out.print("Masukkan Omzet Bulanan (Rp): ");
            if (sc.hasNextLong()) {
                omzet = sc.nextLong();
                if (omzet < 0) {
                    System.out.println("Omzet tidak boleh negatif. Silakan ulangi.");
                    inputValid = false;
                }
            } else {
                System.out.println("Input omzet tidak valid. Silakan ulangi.");
                omzet = -1; // Set ke nilai tidak valid
                inputValid = false;
                sc.next(); // Membersihkan buffer
            }

            // Input Rating (1-100)
            if (inputValid) {
                System.out.print("Masukkan Rating Kinerja (1-100): ");
                if (sc.hasNextInt()) {
                    rating = sc.nextInt();
                    if (rating < 1 || rating > 100) {
                        System.out.println("Rating harus dalam rentang 1 hingga 100. Silakan ulangi.");
                        inputValid = false;
                    }
                } else {
                    System.out.println("Input rating tidak valid. Silakan ulangi.");
                    rating = -1; // Set ke nilai tidak valid
                    inputValid = false;
                    sc.next(); // Membersihkan buffer
                }
            } else {
                rating = -1; // Jika omzet sudah tidak valid, lewati input rating
            }

            // Input Sertifikasi (ya/tidak)
            if (inputValid) {
                System.out.print("Memiliki Sertifikasi Profesional (ya/tidak): ");
                sertifikasi = sc.next().toLowerCase();
                if (!sertifikasi.equals("ya") && !sertifikasi.equals("tidak")) {
                    System.out.println("Input sertifikasi tidak valid. Masukkan 'ya' atau 'tidak'. Silakan ulangi.");
                    inputValid = false;
                }
            } else {
                sertifikasi = "tidak"; // Default jika input sebelumnya sudah gagal
            }
            sc.nextLine(); // Membersihkan buffer
        } while (!inputValid);

    
        // Reset persen komisi dan bonus sebelum perhitungan
        persenKomisiAwal = 0;
        bonusSertifikasi = 0;
        
        // 2. Tentukan Komisi Awal Berdasarkan Rating dan Omzet
        if (rating < 70) {
            persenKomisiAwal = 0;
            System.out.println("\n[Rating di bawah 70. Komisi tidak memenuhi syarat (0%).");
        } else {
            // RMenentukan persentase komisi awal berdasarkan tier omzet
            if (omzet < 50000000) { // < 50.000.000
                persenKomisiAwal = 0.01; // 1%
            } else if (omzet < 100000000) { // 50.000.000 - < 100.000.000
                persenKomisiAwal = 0.02; // 2%
            } else { // >= 100.000.000
                persenKomisiAwal = 0.03; // 3%
            }

            // 3. Peningkatan karena Rating Tinggi
            persenKomisiAkhir = persenKomisiAwal; // Mulai dari komisi awal

            if (rating >= 90) {
                
                persenKomisiAkhir += 0.01; 
                System.out.println("\n[INFO] Bonus Rating Tinggi (+1%): Persentase komisi naik menjadi " + 
                                   String.format("%.0f%%", persenKomisiAkhir * 100));
            }

            // 4. Bonus Sertifikasi
            if (sertifikasi.equals("ya")) {
                // Jika memenuhi syarat komisi (rating >= 70) dan sertifikasi = ya, tambah Rp 500.000
                bonusSertifikasi = 500000;
                System.out.println("[INFO] Bonus Sertifikasi diberikan: Rp 500.000");
            }
        }

        // 5. Hitung Total Komisi
        double komisiDariOmzet = persenKomisiAkhir * omzet;
        totalKomisi = komisiDariOmzet + bonusSertifikasi;

        // 6. Tampilkan Rincian Perhitungan
        System.out.println("\n=================================================");
        System.out.println("                RINCIAN KOMISI                   ");
        System.out.println("=================================================");
        System.out.println("Omzet Bulanan (Rp)     : " + omzet);
        System.out.println("Rating Kinerja         : " + rating);
        System.out.println("Sertifikasi            : " + (sertifikasi.equals("ya") ? "Ya" : "Tidak"));
        System.out.println("-------------------------------------------------");
        
        System.out.printf("Persentase Awal Komisi : %.0f%%\n", persenKomisiAwal * 100);
        System.out.printf("Persentase Akhir Komisi: %.0f%%\n", persenKomisiAkhir * 100);
        System.out.printf("Komisi dari Omzet (%.0f%%): Rp %,.2f\n", 
                          persenKomisiAkhir * 100, komisiDariOmzet);
        System.out.printf("Bonus Sertifikasi      : Rp %,d\n", bonusSertifikasi);
        System.out.println("-------------------------------------------------");
        System.out.printf("TOTAL KOMISI           : Rp %,.2f\n", totalKomisi);
        System.out.println("=================================================");

        sc.close();
    }
}