package TugasPraktik3;

public class Makanan extends MenuItem {
    private String jenisMakanan; // Contoh: Berat, Ringan, Kuah

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }

    // Polymorphism: Mengisi body metode abstrak
    @Override
    public void tampilMenu() {
        System.out.printf("- %-18s [Harga: Rp%,.0f] (Kategori: %s, Jenis: %s)\n", 
                nama, harga, kategori, jenisMakanan);
    }

    @Override
    public String toFileString() {
        return String.format("MAKANAN;%s;%.0f;%s", nama, harga, jenisMakanan);
    }
}