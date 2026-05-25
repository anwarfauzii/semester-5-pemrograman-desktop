package TugasPraktik3;

public class Minuman extends MenuItem {
    private String jenisMinuman; // Contoh: Dingin, Panas, Blender

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() { return jenisMinuman; }

    @Override
    public void tampilMenu() {
        System.out.printf("- %-18s [Harga: Rp%,.0f] (Kategori: %s, Jenis: %s)\n", 
                nama, harga, kategori, jenisMinuman);
    }

    @Override
    public String toFileString() {
        return String.format("MINUMAN;%s;%.0f;%s", nama, harga, jenisMinuman);
    }
}