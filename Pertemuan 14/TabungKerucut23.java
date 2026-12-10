public class TabungKerucut23 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }
    public static void main(String[] args) {
    }
}