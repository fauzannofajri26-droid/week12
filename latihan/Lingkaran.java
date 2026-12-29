public class Lingkaran {
    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        Lingkaran l = new Lingkaran(7);
        System.out.println("=== Lingkaran ===");
        System.out.printf("Jari-jari : %.2f%n", l.jariJari);
        System.out.printf("Luas      : %.2f%n", l.luas());
        System.out.printf("Keliling  : %.2f%n", l.keliling());
    }
}