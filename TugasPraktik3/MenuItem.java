package TugasPraktik3;

public abstract class MenuItem {
    // Encapsulation: Atribut diset private/protected
    protected String nama;
    protected double harga;
    protected String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    // Metode Abstrak
    public abstract void tampilMenu();
    
    // Metode bantuan untuk menyimpan data ke file teks
    public abstract String toFileString();
}