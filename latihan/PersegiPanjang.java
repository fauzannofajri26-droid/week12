public class PersegiPanjang {
    double p;
    double l;

    public PersegiPanjang(double p, double l) {
        this.p = p;
        this.l = l;
    }

    public double luas() {
        return p * l;
    }

    public double keliling() {
        return 2 * (p + l);
    }

    public boolean persegi() {
        return p == l;
    }

    public static void main(String[] args) {
        PersegiPanjang pp1 = new PersegiPanjang(10, 5);
        System.out.println("=== Persegi Panjang 1 ===");
        System.out.println("Luas        : " + pp1.luas());
        System.out.println("Keliling    : " + pp1.keliling());
        System.out.println("Persegi?    : " + pp1.persegi());

        PersegiPanjang pp2 = new PersegiPanjang(6, 6);
        System.out.println("\n=== Persegi Panjang 2 ===");
        System.out.println("Luas        : " + pp2.luas());
        System.out.println("Keliling    : " + pp2.keliling());
        System.out.println("Persegi?    : " + pp2.persegi());
    }
}