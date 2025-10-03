public class MainHybrid {
    public static void main(String[] args) {
        Kucing k = new Kucing(2, "Kitty", "Rumah", "Mamalia", 4, true, "Persia", "Putih", true);
        k.tumbuh();
        k.bermain();

        Anjing a = new Anjing(3, "Doggy", "Rumah", "Mamalia", 4, true, "Bulldog", "Coklat", "1234");
        a.tumbuh();
        a.bermain();
        System.out.println("Verifikasi PIN 1234: " + a.verifikasiPin("1234"));
    }
}
