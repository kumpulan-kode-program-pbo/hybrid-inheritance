public class Anjing extends Hewan implements Peliharaan {
    public String ras;
    public String warna;
    private String pinSandi;

    public Anjing(int umur, String nama, String habitat, String jenis, int jumlahKaki, boolean karnivora,
                  String ras, String warna, String pinSandi) {
        super(umur, nama, habitat, jenis, jumlahKaki, karnivora);
        this.ras = ras;
        this.warna = warna;
        this.pinSandi = pinSandi;
    }

    public boolean verifikasiPin(String pin) {
        return this.pinSandi.equals(pin);
    }

    @Override
    public void bermain() {
        System.out.println("Anjing sedang mengejar bola.");
    }
}
