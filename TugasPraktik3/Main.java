package TugasPraktik3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu manajerMenu = new Menu();
        
        manajerMenu.muatMenuDariFile();

        int pilihan = 0;
        do {
            System.out.println("\n===== APLIKASI UT-RESTO (VERSI PBO) =====");
            System.out.println("1. Tampilkan Menu Restoran");
            System.out.println("2. Terima Pesanan Pelanggan");
            System.out.println("3. Panel Manajemen Menu (Tambah/Edit/Hapus)");
            System.out.println("4. Keluar & Simpan Data");
            System.out.print("Pilih opsi (1-4): ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("[Validasi] Masukkan angka murni!");
                scanner.next();
                continue;
            }
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    manajerMenu.tampilkanSemuaMenu();
                    break;
                case 2:
                    prosesPemesanan(scanner, manajerMenu);
                    break;
                case 3:
                    jalankanMenuPemilik(scanner, manajerMenu);
                    break;
                case 4:
                    manajerMenu.simpanMenuKeFile();
                    System.out.println("Terima kasih! Sesi program diakhiri.");
                    break;
                default:
                    System.out.println("Pilihan salah! Sila ulangi.");
            }
        } while (pilihan != 4);
    }

    private static void jalankanMenuPemilik(Scanner input, Menu menu) {
        int opsi;
        do {
            System.out.println("\n--- PANEL PEMILIK RESTORAN ---");
            System.out.println("1. Tambah Item/Diskon Baru");
            System.out.println("2. Edit Item/Diskon");
            System.out.println("3. Hapus Item/Diskon");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih Aksi (1-4): ");
            opsi = input.nextInt();
            input.nextLine();

            if (opsi == 1) {
                prosesTambahMenu(input, menu);
            } else if (opsi == 2) {
                prosesEditMenu(input, menu);
            } else if (opsi == 3) {
                prosesHapusMenu(input, menu);
            }
        } while (opsi != 4);
    }

    private static void prosesTambahMenu(Scanner input, Menu menu) {
        System.out.println("\n--- TAMBAH MENU ITEM ---");
        System.out.println("1. Makanan\n2. Minuman\n3. Diskon Spesifik");
        System.out.print("Pilih Jenis: ");
        int jenis = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan Nama Item/Promo Baru: ");
        String nama = input.nextLine();

        if (jenis == 1) {
            // Khusus Makanan
            System.out.print("Masukkan Harga: ");
            double harga = input.nextDouble();
            input.nextLine(); // Clear buffer
            System.out.print("Masukkan Jenis Makanan (contoh: Makanan Berat / Camilan / Kuah): ");
            String detail = input.nextLine();
            
            menu.tambahItem(new Makanan(nama, harga, detail));
            System.out.println("[Sistem] Sukses menambahkan menu Makanan baru.");

        } else if (jenis == 2) {
            // Khusus Minuman
            System.out.print("Masukkan Harga: ");
            double harga = input.nextDouble();
            input.nextLine(); // Clear buffer
            System.out.print("Masukkan Jenis Minuman (contoh: Dingin / Panas / Hangat): ");
            String detail = input.nextLine();
            
            menu.tambahItem(new Minuman(nama, harga, detail));
            System.out.println("[Sistem] Sukses menambahkan menu Minuman baru.");

        } else if (jenis == 3) {
            
            menu.tampilkanSemuaMenu();
            // Khusus Diskon (Tetap seperti sebelumnya)
            System.out.print("Masukkan Nama Tepat Menu yang ingin di-diskon: ");
            String target = input.nextLine();
            System.out.print("Masukkan Besar Potongan Diskon (1-100%): ");
            double pot = input.nextDouble();
            input.nextLine();
            
            menu.tambahItem(new Diskon(nama, target, pot));
            System.out.println("[Sistem] Sukses mendaftarkan diskon menu.");
        }
    }

    private static void prosesEditMenu(Scanner input, Menu menu) {
        menu.tampilkanSemuaMenu();
        System.out.print("Masukkan nomor item yang ingin diedit (0 untuk batal): ");
        int no = input.nextInt();
        input.nextLine();

        if (no <= 0 || no > menu.getDaftarMenu().size()) return;

        MenuItem item = menu.getDaftarMenu().get(no - 1);
        System.out.println("Mengedit: " + item.getNama());

        System.out.print("Apakah Anda yakin ingin mengubah data ini? (Ya/Tidak): ");
        if (!input.nextLine().equalsIgnoreCase("Ya")) {
            System.out.println("Edit dibatalkan.");
            return;
        }

        if (item instanceof Diskon) {
            Diskon d = (Diskon) item;
            System.out.print("Masukkan Nama Target Menu Baru: ");
            d.setMenuTarget(input.nextLine());
            System.out.print("Masukkan Besar Diskon Baru (1-100%): ");
            d.setBesarDiskon(input.nextDouble());
            input.nextLine();
        } else {
            System.out.print("Masukkan Harga Baru: ");
            double hargaBaru = input.nextDouble();
            input.nextLine();
            // Mengubah harga via setter tersamar di objek (atau buat setter harga di MenuItem)
            // Untuk simplisitas, kita set field harga yang protected di MenuItem
            item.harga = hargaBaru; 
        }
        System.out.println("[Sistem] Data berhasil diperbarui!");
    }

    private static void prosesHapusMenu(Scanner input, Menu menu) {
        menu.tampilkanSemuaMenu();
        System.out.print("Masukkan nomor item yang ingin dihapus (0 untuk batal): ");
        int no = input.nextInt();
        input.nextLine();

        if (no <= 0 || no > menu.getDaftarMenu().size()) return;

        System.out.print("Apakah Anda YAKIN ingin menghapus item ini permanen? (Ya/Tidak): ");
        if (input.nextLine().equalsIgnoreCase("Ya")) {
            menu.hapusItem(no - 1);
            System.out.println("[Sistem] Item sukses dihapus dari database.");
        } else {
            System.out.println("Penghapusan digagalkan.");
        }
    }

    private static void prosesPemesanan(Scanner input, Menu menu) {
        if (menu.getDaftarMenu().isEmpty()) {
            System.out.println("[Sistem] Restoran belum memiliki menu.");
            return;
        }

        Pesanan orderBaru = new Pesanan();
        menu.tampilkanSemuaMenu();
        System.out.println("Masukkan nama Makanan/Minuman untuk membeli (Diskon otomatis memotong). Ketik 'selesai' jika telah usai.");

        while (true) {
            System.out.print("Input Nama Menu: ");
            String namaItem = input.nextLine().trim();

            if (namaItem.equalsIgnoreCase("selesai")) break;

            try {
                MenuItem ditemukan = menu.cariMenu(namaItem);
                
                if (ditemukan instanceof Diskon) {
                    System.out.println("[Peringatan] Anda tidak bisa membeli item 'Diskon'. Diskon akan otomatis memotong saat Anda menginput makanan/minuman yang tepat!");
                    continue;
                }
                
                System.out.print("Masukkan Jumlah Beli (Qty): ");
                int qty = input.nextInt();
                input.nextLine();
                
                orderBaru.tambahPesanan(ditemukan, qty);
                System.out.println("✓ Berhasil memasukkan " + ditemukan.getNama() + " ke daftar order.");
            } catch (Exception e) {
                System.out.println("[Peringatan Exception] " + e.getMessage());
            }
        }

        if (!orderBaru.isEmpty()) {
            orderBaru.prosesDanSimpanStruk(menu.getDaftarMenu());
        }
    }
}