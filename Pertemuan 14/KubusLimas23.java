public class KubusLimas23 {
    static int luasPersegi(int s) {
        return s * s;
    }
    static int volumeKubus(int s) {
        return s * s * s;
    }
    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }
    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0;
    }
    public static void main(String[] args) {

    }
}