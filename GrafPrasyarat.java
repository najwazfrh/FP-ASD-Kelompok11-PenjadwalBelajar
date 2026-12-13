public class GrafPrasyarat {
    private int jumlahMateri;
    private String[] namaMateri;
    private int[][] panahKeluar;
    private int[] jumlahPanahKeluar;
    private int[] inDegree;

    public GrafPrasyarat(Materi[] materi) {
        jumlahMateri = materi.length;
        namaMateri = new String[jumlahMateri];
        panahKeluar = new int[jumlahMateri][jumlahMateri];
        jumlahPanahKeluar = new int[jumlahMateri];
        inDegree = new int[jumlahMateri];

        // 1) Tambahkan semua materi sebagai titik
        for (int i = 0; i < jumlahMateri; i++) {
            namaMateri[i] = materi[i].getNama();
        }

        // 2) Tambahkan panah: prasyarat -> materi
        for (int i = 0; i < jumlahMateri; i++) {
            String[] prasyarat = materi[i].getPrasyarat();
            for (int p = 0; p < prasyarat.length; p++) {
                int dari = cariIndeks(prasyarat[p]);
                if (dari == -1) {
                    throw new IllegalStateException("Prasyarat \"" + prasyarat[p] + "\" untuk materi \""
                            + namaMateri[i] + "\" tidak ditemukan.");
                }
                tambahPanah(dari, i);
            }
        }
    }

    private int cariIndeks(String nama) {
        for (int i = 0; i < jumlahMateri; i++) {
            if (namaMateri[i].equals(nama)) {
                return i;
            }
        }
        return -1;
    }

    private void tambahPanah(int dari, int ke) {
        panahKeluar[dari][jumlahPanahKeluar[dari]] = ke;
        jumlahPanahKeluar[dari]++;
        inDegree[ke]++;
    }

    public String[] topologicalSort() {
        int[] sisa = new int[jumlahMateri];
        for (int i = 0; i < jumlahMateri; i++) {
            sisa[i] = inDegree[i];
        }
        boolean[] sudahDiambil = new boolean[jumlahMateri]; // awalnya semua false
        String[] hasil = new String[jumlahMateri];
        int jumlahHasil = 0;

        while (jumlahHasil < jumlahMateri) {
            // Langkah 1: cari dari atas materi yang belum diambil dan sisa prasyaratnya 0
            int pilih = -1;
            for (int i = 0; i < jumlahMateri && pilih == -1; i++) {
                if (!sudahDiambil[i] && sisa[i] == 0) {
                    pilih = i;
                }
            }

            // Tidak ketemu satu pun -> sisa materi saling menunggu (prasyarat melingkar)
            if (pilih == -1) {
                String bermasalah = "";
                for (int i = 0; i < jumlahMateri; i++) {
                    if (!sudahDiambil[i]) {
                        if (!bermasalah.isEmpty()) {
                            bermasalah = bermasalah + ", ";
                        }
                        bermasalah = bermasalah + namaMateri[i];
                    }
                }
                throw new IllegalStateException("Prasyarat melingkar pada materi: " + bermasalah);
            }

            // Langkah 2: ambil materi itu dan catat sebagai urutan belajar
            sudahDiambil[pilih] = true;
            hasil[jumlahHasil] = namaMateri[pilih];
            jumlahHasil++;

            // Langkah 3: materi yang menunggu materi ini, sisa prasyaratnya berkurang 1
            for (int k = 0; k < jumlahPanahKeluar[pilih]; k++) {
                int berikut = panahKeluar[pilih][k];
                sisa[berikut]--;
            }
        }
        return hasil;
    }
}
