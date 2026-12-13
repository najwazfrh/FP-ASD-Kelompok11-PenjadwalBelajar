public class Penjadwal {
    public static final int MATERI_PER_HARI_STANDAR = 2;

    private int materiPerHari; // jatah yang akhirnya dipakai

    /**
     * @param urutPrioritas matkul yang SUDAH diurutkan Merge Sort (skor terbesar dulu)
     */
    public HariBelajar[] buatJadwal(MataKuliah[] urutPrioritas) {
        materiPerHari = MATERI_PER_HARI_STANDAR;
        while (true) {
            HariBelajar[] jadwal = cobaBuatJadwal(urutPrioritas, materiPerHari);
            if (jadwal != null) {
                return jadwal; // semua materi muat sebelum ujian
            }
            materiPerHari++;   // tidak muat -> naikkan jatah lalu coba lagi
        }
    }

    public int getMateriPerHari() {
        return materiPerHari;
    }

    private HariBelajar[] cobaBuatJadwal(MataKuliah[] matkul, int jatah) {
        // posisi[k] = indeks materi berikutnya yang belum dijadwalkan untuk matkul ke-k
        int[] posisi = new int[matkul.length];

        // Paling banyak 1 hari per materi, jadi array sebesar total materi pasti cukup
        int totalMateri = 0;
        for (int k = 0; k < matkul.length; k++) {
            totalMateri += matkul[k].getUrutanMateri().length;
        }
        HariBelajar[] jadwal = new HariBelajar[totalMateri];
        int jumlahHari = 0;
        int hariKe = 1; // hari ini = hari ke-1

        while (masihAdaMateri(matkul, posisi)) {
            HariBelajar hari = new HariBelajar(hariKe, jatah);
            boolean ulangiPutaran = true;

            while (ulangiPutaran) {
                boolean adaYangDiambil = false;

                // Satu putaran: tiap matkul (urut prioritas) dapat 1 materi
                for (int k = 0; k < matkul.length; k++) {
                    MataKuliah mk = matkul[k];
                    String[] urutan = mk.getUrutanMateri();

                    if (hari.jumlahMateri() < jatah && posisi[k] < urutan.length) {
                        // Materi harus selesai SEBELUM hari ujian
                        if (hariKe > mk.getSisaHari()) {
                            return null;
                        }
                        hari.tambahMateri(urutan[posisi[k]] + " (" + mk.getSingkatan() + ")");
                        posisi[k]++;
                        adaYangDiambil = true;
                    }
                }

                ulangiPutaran = jatah > MATERI_PER_HARI_STANDAR
                        && adaYangDiambil
                        && hari.jumlahMateri() < jatah;
            }

            jadwal[jumlahHari] = hari;
            jumlahHari++;
            hariKe++;
        }

        // Potong array sesuai jumlah hari yang benar-benar terisi
        HariBelajar[] hasil = new HariBelajar[jumlahHari];
        for (int i = 0; i < jumlahHari; i++) {
            hasil[i] = jadwal[i];
        }
        return hasil;
    }

    private boolean masihAdaMateri(MataKuliah[] matkul, int[] posisi) {
        for (int k = 0; k < matkul.length; k++) {
            if (posisi[k] < matkul[k].getUrutanMateri().length) {
                return true;
            }
        }
        return false;
    }
}
