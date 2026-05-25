package TugasPraktik3;

import java.io.*;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> itemDipesan = new ArrayList<>();
    private ArrayList<Integer> jumlahDipesan = new ArrayList<>();
    private final String FILE_STRUK = "struk_terakhir.txt";

    public void tambahPesanan(MenuItem item, int qty) {
        itemDipesan.add(item);
        jumlahDipesan.add(qty);
    }

    public boolean isEmpty() {
        return itemDipesan.isEmpty();
    }

    public void prosesDanSimpanStruk(ArrayList<MenuItem> semuaMenu) {
        double totalDasarKotor = 0;
        double totalPotonganDiskon = 0;

        StringBuilder detailBarang = new StringBuilder();

        for (int i = 0; i < itemDipesan.size(); i++) {
            MenuItem item = itemDipesan.get(i);
            int qty = jumlahDipesan.get(i);
            
            double hargaAsli = item.getHarga();
            double hargaSetelahDiskon = hargaAsli;
            double persenDiskon = 0;

            // Cari tahu apakah item ini memiliki diskon yang terdaftar di menu utama
            for (MenuItem m : semuaMenu) {
                if (m instanceof Diskon) {
                    Diskon d = (Diskon) m;
                    if (d.getMenuTarget().equalsIgnoreCase(item.getNama())) {
                        persenDiskon = d.getBesarDiskon();
                        hargaSetelahDiskon = hargaAsli * (1 - (persenDiskon / 100));
                        break;
                    }
                }
            }

            double subtotalItemAsli = hargaAsli * qty;
            double subtotalItemDiskon = hargaSetelahDiskon * qty;
            
            totalDasarKotor += subtotalItemAsli;
            totalPotonganDiskon += (subtotalItemAsli - subtotalItemDiskon);

            // Menyusun struk per baris
            if (persenDiskon > 0) {
                detailBarang.append(String.format("%-20s %-5d Rp%,.0f (Disc %.0f%% -> Rp%,.0f)\n", 
                        item.getNama(), qty, subtotalItemAsli, persenDiskon, subtotalItemDiskon));
            } else {
                detailBarang.append(String.format("%-20s %-5d Rp%,.0f\n", item.getNama(), qty, subtotalItemAsli));
            }
        }

        double totalSetelahDiskon = totalDasarKotor - totalPotonganDiskon;
        double pajak = totalSetelahDiskon * 0.10;
        double biayaPelayanan = 20000;
        double grandTotal = totalSetelahDiskon + pajak + biayaPelayanan;

        // Merakit Struk Final
        StringBuilder struk = new StringBuilder();
        struk.append("\n=============================================\n");
        struk.append("               STRUK RESTORAN UT-RESTO       \n");
        struk.append("=============================================\n");
        struk.append(String.format("%-20s %-5s %-15s\n", "Item", "Qty", "Subtotal"));
        struk.append("---------------------------------------------\n");
        struk.append(detailBarang);
        struk.append("---------------------------------------------\n");
        struk.append(String.format("%-30s: Rp%,.0f\n", "Total Harga Menu (Normal)", totalDasarKotor));
        if (totalPotonganDiskon > 0) {
            struk.append(String.format("%-30s: -Rp%,.0f\n", "Total Potongan Diskon", totalPotonganDiskon));
        }
        struk.append(String.format("%-30s: Rp%,.0f\n", "Pajak Restoran (10%)", pajak));
        struk.append(String.format("%-30s: Rp%,.0f\n", "Biaya Pelayanan", biayaPelayanan));
        struk.append("---------------------------------------------\n");
        struk.append(String.format("TOTAL AKHIR YANG HARUS DIBAYAR: Rp%,.0f\n", grandTotal));
        struk.append("=============================================\n");

        System.out.print(struk.toString());

        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_STRUK))) {
            out.print(struk.toString());
            System.out.println("[File] Struk berhasil dicetak ke " + FILE_STRUK);
        } catch (IOException e) {
            System.out.println("[Error File] Gagal mencetak struk: " + e.getMessage());
        }
    }
}