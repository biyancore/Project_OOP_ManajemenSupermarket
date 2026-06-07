package Model.ModelSupermarket;

public interface MetodePembayaran {
    double hitungTotalAkhir(double totalBelanja);
    double getBiayaAdmin(double totalBelanja);
    String getNamaMetode();
}