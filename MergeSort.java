public class MergeSort {

    public static MataKuliah[] sort(MataKuliah[] data) {
        // Basis rekursi: array berisi 0 atau 1 elemen sudah pasti urut
        if (data.length <= 1) {
            return data;
        }

        // 1) Bagi dua
        int tengah = data.length / 2;
        MataKuliah[] kiri = new MataKuliah[tengah];
        MataKuliah[] kanan = new MataKuliah[data.length - tengah];
        for (int i = 0; i < tengah; i++) {
            kiri[i] = data[i];
        }
        for (int i = tengah; i < data.length; i++) {
            kanan[i - tengah] = data[i];
        }

        // 2) Urutkan masing-masing bagian (rekursif)
        kiri = sort(kiri);
        kanan = sort(kanan);

        // 3) Gabungkan dua bagian yang sudah urut
        return merge(kiri, kanan);
    }

    private static MataKuliah[] merge(MataKuliah[] kiri, MataKuliah[] kanan) {
        MataKuliah[] hasil = new MataKuliah[kiri.length + kanan.length];
        int i = 0; // penunjuk di bagian kiri
        int j = 0; // penunjuk di bagian kanan
        int k = 0; // penunjuk di hasil

        // Bandingkan elemen terdepan kedua bagian, ambil yang skornya lebih besar
        while (i < kiri.length && j < kanan.length) {
            // Pakai >= supaya kalau skor sama, yang dari kiri (input lebih awal) didahulukan -> stabil
            if (kiri[i].getSkor() >= kanan[j].getSkor()) {
                hasil[k] = kiri[i];
                i++;
            } else {
                hasil[k] = kanan[j];
                j++;
            }
            k++;
        }

        // Sisa elemen (salah satu bagian sudah habis)
        while (i < kiri.length) {
            hasil[k] = kiri[i];
            i++;
            k++;
        }
        while (j < kanan.length) {
            hasil[k] = kanan[j];
            j++;
            k++;
        }
        return hasil;
    }
}
