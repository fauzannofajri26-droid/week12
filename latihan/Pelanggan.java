public class Pelanggan {
    String nama;
    static int jumlahObjek = 0;

    public Pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++;
    }

    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("Andi");
        Pelanggan p2 = new Pelanggan("Siti");
        Pelanggan p3 = new Pelanggan("Rina");

        System.out.println("Pelanggan terdaftar: " + p1.nama + ", " + p2.nama + ", " + p3.nama);
        System.out.println("Total objek Pelanggan yang dibuat: " + Pelanggan.getJumlahObjek());
    }
}