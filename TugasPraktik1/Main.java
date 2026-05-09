package TugasPraktik1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Inisialisasi Data Menu menggunakan Array
        Menu[] daftarMenu = {
            new Menu("Nasi Padang", 25000, "Makanan"),
            new Menu("Ayam Bakar", 20000, "Makanan"),
            new Menu("Sate Kambing", 30000, "Makanan"),
            new Menu("Rendang", 35000, "Makanan"),
            new Menu("Es Teh", 5000, "Minuman"),
            new Menu("Es Jeruk", 7000, "Minuman"),
            new Menu("Jus Alpukat", 12000, "Minuman"),
            new Menu("Kopi Hitam", 8000, "Minuman")
        };

        // Menampilkan Menu (Manual karena dilarang pakai perulangan)
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        System.out.println("[MAKANAN]");
        System.out.println("1. " + daftarMenu[0].nama + " - Rp" + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " - Rp" + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " - Rp" + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " - Rp" + daftarMenu[3].harga);
        System.out.println("[MINUMAN]");
        System.out.println("5. " + daftarMenu[4].nama + " - Rp" + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " - Rp" + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " - Rp" + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " - Rp" + daftarMenu[7].harga);
        System.out.println("----------------------------");

        // 2. Pemesanan (Maksimal 4 Menu)
        System.out.println("Masukkan pesanan Anda (Format: Nama Menu = Jumlah)");
        
        // Pesanan 1
        System.out.print("Pesanan 1: ");
        String line1 = input.nextLine();
        // Pesanan 2
        System.out.print("Pesanan 2: ");
        String line2 = input.nextLine();
        // Pesanan 3
        System.out.print("Pesanan 3: ");
        String line3 = input.nextLine();
        // Pesanan 4
        System.out.print("Pesanan 4: ");
        String line4 = input.nextLine();

        // 3. Menghitung Biaya (Logika parsing sederhana)
        double totalAwal = 0;
        
        // Contoh proses perhitungan manual per baris input
        totalAwal += hitungHarga(line1, daftarMenu);
        totalAwal += hitungHarga(line2, daftarMenu);
        totalAwal += hitungHarga(line3, daftarMenu);
        totalAwal += hitungHarga(line4, daftarMenu);

        // Biaya Tambahan
        double pajak = totalAwal * 0.10;
        double biayaLayanan = 20000;
        double totalKeseluruhan = totalAwal + pajak + biayaLayanan;

        // Logika Diskon & Promo
        double diskon = 0;
        String infoPromo = "-";

        if (totalKeseluruhan > 100000) {
            diskon = totalKeseluruhan * 0.10;
            infoPromo = "Diskon 10% karena pesanan > Rp100rb";
        } else if (totalKeseluruhan > 50000) {
            infoPromo = "Promo Beli 1 Gratis 1 Minuman (Berlaku)";
        }

        double totalAkhir = totalKeseluruhan - diskon;

        // 4. Mencetak Struk
        System.out.println("\n========= STRUK PESANAN =========");
        System.out.println("Detail Pesanan:");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println("---------------------------------");
        System.out.println("Total Dasar     : Rp" + totalAwal);
        System.out.println("Pajak (10%)     : Rp" + pajak);
        System.out.println("Biaya Pelayanan : Rp" + biayaLayanan);
        System.out.println("Total Biaya     : Rp" + totalKeseluruhan);
        System.out.println("Promo/Diskon    : " + infoPromo);
        if (diskon > 0) {
            System.out.println("Potongan Harga  : -Rp" + diskon);
        }
        System.out.println("TOTAL AKHIR     : Rp" + totalAkhir);
        System.out.println("=================================");
    }

    // Method pembantu untuk mencari harga berdasarkan nama menu
    public static double hitungHarga(String inputLine, Menu[] daftar) {
        if (inputLine.isEmpty() || !inputLine.contains("=")) return 0;
        
        String[] part = inputLine.split("=");
        String nama = part[0].trim();
        int jumlah = Integer.parseInt(part[1].trim());
        double hargaItem = 0;

        // Menggunakan struktur keputusan untuk mencari harga (Pengganti loop)
        if (nama.equalsIgnoreCase(daftar[0].nama)) hargaItem = daftar[0].harga;
        else if (nama.equalsIgnoreCase(daftar[1].nama)) hargaItem = daftar[1].harga;
        else if (nama.equalsIgnoreCase(daftar[2].nama)) hargaItem = daftar[2].harga;
        else if (nama.equalsIgnoreCase(daftar[3].nama)) hargaItem = daftar[3].harga;
        else if (nama.equalsIgnoreCase(daftar[4].nama)) hargaItem = daftar[4].harga;
        else if (nama.equalsIgnoreCase(daftar[5].nama)) hargaItem = daftar[5].harga;
        else if (nama.equalsIgnoreCase(daftar[6].nama)) hargaItem = daftar[6].harga;
        else if (nama.equalsIgnoreCase(daftar[7].nama)) hargaItem = daftar[7].harga;

        return hargaItem * jumlah;
    }
}