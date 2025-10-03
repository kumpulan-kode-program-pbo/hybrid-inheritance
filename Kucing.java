public class Kucing extends Hewan implements Peliharaan {
    public String ras;
    private String warna;
    private boolean jinak;

    public Kucing(int umur, String nama, String habitat, String jenis, int jumlahKaki, boolean karnivora,
                  String ras, String warna, boolean jinak) {
        super(umur, nama, habitat, jenis, jumlahKaki, karnivora);
        this.ras = ras;
        this.warna = warna;
        this.jinak = jinak;
    }

    @Override
    public void bermain() {
        System.out.println("Kucing sedang bermain bola.");
    }

    public String getWarna() {
        return warna;
    }

    public boolean isJinak() {
        return jinak;
    }
}
