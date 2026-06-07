package Model.ModelSupermarket;

public class PembayaranTunai implements MetodePembayaran {
    @Override
    public double hitungTotalAkhir(double totalBelanja) {
        return totalBelanja; // Tunai tidak ada admin
    }

    @Override
    public double getBiayaAdmin(double totalBelanja) {
        return 0; // Admin Rp 0
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }
    
    @Override
    public String toString() {
        return getNamaMetode(); // Biar muncul tulisan "Tunai" di pilihan GUI nanti
    }
}