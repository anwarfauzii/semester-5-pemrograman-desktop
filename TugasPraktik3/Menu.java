package TugasPraktik3;

import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private final String FILE_NAME = "daftar_menu.txt";

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    // FITUR BARU: Hapus item dari ArrayList berdasarkan indeks
    public void hapusItem(int indeks) {
        if (indeks >= 0 && indeks < daftarMenu.size()) {
            daftarMenu.remove(indeks);
        }
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void tampilkanSemuaMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("[Sistem] Menu masih kosong.");
            return;
        }
        
        System.out.println("\n===========================================");
        System.out.println("               MENU RESTORAN               ");
        System.out.println("===========================================");
    
        // 1. Tampilkan Kategori Makanan
        System.out.println("[ MAKANAN ]");
        boolean adaMakanan = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Makanan) {
                System.out.print(" (" + (i + 1) + ") "); // Menampilkan nomor urut asli untuk Edit/Hapus
                daftarMenu.get(i).tampilMenu();
                adaMakanan = true;
            }
        }
        if (!adaMakanan) System.out.println(" (Belum ada menu makanan)");
    
        // 2. Tampilkan Kategori Minuman
        System.out.println("\n[ MINUMAN ]");
        boolean adaMinuman = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Minuman) {
                System.out.print(" (" + (i + 1) + ") ");
                daftarMenu.get(i).tampilMenu();
                adaMinuman = true;
            }
        }
        if (!adaMinuman) System.out.println(" (Belum ada menu minuman)");
    
        // 3. Tampilkan Promo / Diskon Aktif
        System.out.println("\n[ PROMO & DISKON AKTIF ]");
        boolean adaDiskon = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Diskon) {
                System.out.print(" (" + (i + 1) + ") ");
                daftarMenu.get(i).tampilMenu();
                adaDiskon = true;
            }
        }
        if (!adaDiskon) System.out.println(" (Tidak ada promo diskon yang aktif)");
    
        System.out.println("===========================================");
    }

    public MenuItem cariMenu(String nama) throws Exception {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new Exception("Menu '" + nama + "' tidak ditemukan dalam sistem!");
    }

    public void simpanMenuKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (MenuItem item : daftarMenu) {
                writer.println(item.toFileString());
            }
            System.out.println("[File] Daftar menu berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("[Error File] Gagal menyimpan menu: " + e.getMessage());
        }
    }

    public void muatMenuDariFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            daftarMenu.clear();
            while ((line = reader.readLine()) != null) {
                String[] token = line.split(";");
                String tipe = token[0];
                if (tipe.equals("MAKANAN")) {
                    daftarMenu.add(new Makanan(token[1], Double.parseDouble(token[2]), token[3]));
                } else if (tipe.equals("MINUMAN")) {
                    daftarMenu.add(new Minuman(token[1], Double.parseDouble(token[2]), token[3]));
                } else if (tipe.equals("DISKON")) {
                    // Penyesuaian parameter file token[1]=NamaPromo, token[2]=MenuTarget, token[3]=BesarDiskon
                    daftarMenu.add(new Diskon(token[1], token[2], Double.parseDouble(token[3])));
                }
            }
            System.out.println("[File] Data menu berhasil dimuat.");
        } catch (Exception e) {
            System.out.println("[Error File] Gagal memuat data menu: " + e.getMessage());
        }
    }
}