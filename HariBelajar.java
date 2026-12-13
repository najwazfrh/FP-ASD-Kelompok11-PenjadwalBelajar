public class HariBelajar {
    private int hariKe;
    private String[] daftarMateri;
    private int jumlahMateri;

    /** @param hariKe   hari ke-berapa (hari ini = hari ke-1)
     * @param kapasitas jumlah materi maksimal hari itu (jatah per hari) */
    public HariBelajar(int hariKe, int kapasitas) {
        this.hariKe = hariKe;
        this.daftarMateri = new String[kapasitas];
        this.jumlahMateri = 0;
    }

    public void tambahMateri(String materi) {
        daftarMateri[jumlahMateri] = materi;
        jumlahMateri++;
    }

    public int jumlahMateri() {
        return jumlahMateri;
    }

    public int getHariKe() {
        return hariKe;
    }

    public String teksMateri() {
        String teks = "";
        for (int i = 0; i < jumlahMateri; i++) {
            if (i > 0) {
                teks = teks + ", ";
            }
            teks = teks + daftarMateri[i];
        }
        return teks;
    }
}
