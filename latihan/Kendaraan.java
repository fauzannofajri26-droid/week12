public class Kendaraan {
    String merk;
    String tipe;
    int tahunProduksi;

    public Kendaraan(String merk, String tipe, int tahunProduksi) {
        this.merk = merk;
        this.tipe = tipe;
        this.tahunProduksi = tahunProduksi;
    }

    public int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    @Override
    public String toString() {
        return merk + " " + tipe + " (" + tahunProduksi + ")";
    }

    public static void main(String[] args) {
        Kendaraan k = new Kendaraan("Honda", "Vario 160", 2022);
        System.out.println("Kendaraan : " + k.toString());
        System.out.println("Umur      : " + k.umur(2026) + " tahun");
    }
}