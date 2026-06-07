package Model.ModelSupermarket;

public class PembayaranQRIS implements MetodePembayaran {
    private static final double TARIF_ADMIN = 0.001; // 0.1% = 0.001

    @Override
    public double hitungTotalAkhir(double totalBelanja) {
        return totalBelanja + getBiayaAdmin(totalBelanja);
    }

    @Override
    public double getBiayaAdmin(double totalBelanja) {
        return totalBelanja * TARIF_ADMIN;
    }

    @Override
    public String getNamaMetode() {
        return "QRIS (Admin 0.1%)";
    }

    @Override
    public String toString() {
        return getNamaMetode(); // Biar muncul tulisan "QRIS (Admin 0.1%)" di GUI
    }
}