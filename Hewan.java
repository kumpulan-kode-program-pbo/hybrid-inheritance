public class Hewan extends MakhlukHidup {
    public String jenis;
    private int jumlahKaki;
    private boolean karnivora;

    public Hewan(int umur, String nama, String habitat, String jenis, int jumlahKaki, boolean karnivora) {
        super(umur, nama, habitat);
        this.jenis = jenis;
        this.jumlahKaki = jumlahKaki;
        this.karnivora = karnivora;
    }

    public void bersuara() {
        System.out.println("Hewan bersuara.");
    }

    public int getJumlahKaki() {
        return jumlahKaki;
    }

    public boolean isKarnivora() {
        return karnivora;
    }
}
