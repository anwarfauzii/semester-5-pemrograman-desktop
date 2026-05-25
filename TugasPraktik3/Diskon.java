package TugasPraktik3;

public class Diskon extends MenuItem {
    private String menuTarget;   // Nama menu yang mendapatkan diskon
    private double besarDiskon;  // Persentase diskon (1 - 100)

    public Diskon(String namaPromo, String menuTarget, double besarDiskon) {
        // Harga dasar diset 0 karena potongan akan dihitung dinamis saat pemesanan
        super(namaPromo, 0, "Diskon"); 
        this.menuTarget = menuTarget;
        this.besarDiskon = besarDiskon;
    }

    public String getMenuTarget() { return menuTarget; }
    public double getBesarDiskon() { return besarDiskon; }
    
    // Setter untuk fitur Edit
    public void setMenuTarget(String menuTarget) { this.menuTarget = menuTarget; }
    public void setBesarDiskon(double besarDiskon) { this.besarDiskon = besarDiskon; }

    @Override
    public void tampilMenu() {
        System.out.printf("%% %-18s [Potongan: %.0f%% untuk %s] (Kategori: %s)\n", 
                nama, besarDiskon, menuTarget, kategori);
    }

    @Override
    public String toFileString() {
        return String.format("DISKON;%s;%s;%.0f", nama, menuTarget, besarDiskon);
    }
}