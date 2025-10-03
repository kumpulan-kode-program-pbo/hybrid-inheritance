public class MakhlukHidup {
    public int umur;
    private String nama;
    private String habitat;

    public MakhlukHidup(int umur, String nama, String habitat) {
        this.umur = umur;
        this.nama = nama;
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void tumbuh() {
        System.out.println(nama + " sedang tumbuh.");
    }
}
