public class Produk {
    String nama;
    double harga;
    int stok;

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pengurangan harus lebih dari 0.");
        } else if (jumlah > stok) {
            System.out.println("Stok " + nama + " tidak mencukupi! Sisa stok: " + stok);
        } else {
            stok -= jumlah;
            System.out.println("Berhasil mengurangi " + jumlah + " " + nama + ". Sisa stok: " + stok);
        }
    }

    public void tampil() {
        System.out.println(nama + " | Rp" + harga + " | Stok: " + stok);
    }

    public static void main(String[] args) {
        Produk[] daftarProduk = new Produk[3];
        daftarProduk[0] = new Produk("Buku Tulis", 5000, 20);
        daftarProduk[1] = new Produk("Pulpen", 3000, 50);
        daftarProduk[2] = new Produk("Penghapus", 2000, 15);

        System.out.println("=== Stok Awal ===");
        for (Produk p : daftarProduk) {
            p.tampil();
        }

        System.out.println("\n=== Transaksi ===");
        daftarProduk[0].kurangiStok(5);
        daftarProduk[2].kurangiStok(20); // Melebihi stok

        System.out.println("\n=== Stok Akhir ===");
        for (Produk p : daftarProduk) {
            p.tampil();
        }
    }
}