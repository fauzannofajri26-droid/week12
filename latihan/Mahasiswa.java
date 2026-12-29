public class Mahasiswa {
    String nama;
    private double ipk;

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
            System.out.println("IPK " + nama + " berhasil diatur ke: " + this.ipk);
        } else {
            System.out.println("Ditolak! Nilai IPK (" + ipk + ") harus di antara 0 sampai 4.");
        }
    }

    public double getIpk() {
        return ipk;
    }

    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("Budi");
        m.setIpk(3.75); // Valid
        m.setIpk(4.5);  // Ditolak
        m.setIpk(-1.0); // Ditolak
        System.out.println("IPK akhir " + m.nama + ": " + m.getIpk());
    }
}