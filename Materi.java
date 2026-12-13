
public class Materi {
    private String nama;
    // Nama-nama materi yang harus dipelajari sebelum materi ini (boleh kosong)
    private String[] prasyarat;

    public Materi(String nama, String[] prasyarat) {
        this.nama = nama;
        this.prasyarat = prasyarat;
    }

    public String getNama() {
        return nama;
    }

    public String[] getPrasyarat() {
        return prasyarat;
    }
}
