import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final String GARIS = "==========================================================";
    private static final String PESAN_SALAH = "Input tidak valid. Mohon cek kembali data yang Anda masukkan.";

    public static void main(String[] args) {
        tampilkanPembuka();

        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println(GARIS);
            System.out.println("                       MENU UTAMA");
            System.out.println(GARIS);
            System.out.println("1. Tutorial");
            System.out.println("2. Tabel Mata Kuliah (buat jadwal)");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            String pilihan = bacaBaris();

            if (pilihan.equals("1")) {
                tampilkanTutorial();
            } else if (pilihan.equals("2")) {
                menuTabelMatkul();
            } else if (pilihan.equals("0")) {
                jalan = false;
            } else {
                System.out.println(PESAN_SALAH);
            }
        }
        System.out.println("Terima kasih. Semangat belajar!");
    }

    // LAYAR PEMBUKA 
    private static void tampilkanPembuka() {
        System.out.println(GARIS);
        System.out.println("          PENJADWAL BELAJAR MENJELANG ETS/EAS");
        System.out.println("        Sistem Informasi ITS - Semester 2 dan 3");
        System.out.println(GARIS);
        while (true) {
            System.out.print("Ketik START untuk melanjutkan: ");
            if (bacaBaris().equalsIgnoreCase("START")) {
                return;
            }
        }
    }

    // TUTORIAL
    private static void tampilkanTutorial() {
        System.out.println();
        System.out.println(GARIS);
        System.out.println("                        TUTORIAL");
        System.out.println(GARIS);
        System.out.println("1. Pilih menu 2 (Tabel Mata Kuliah).");
        System.out.println("2. Lihat nomor mata kuliah yang ingin dipelajari di tabel.");
        System.out.println("3. Isi 4 baris berikut. Jika lebih dari satu mata kuliah, pisahkan dengan spasi:");
        System.out.println("     Nomor mata kuliah             : 6 7 10");
        System.out.println("     Jenis ujian (ETS/EAS)         : EAS");
        System.out.println("     Sisa hari menuju ujian        : 11 7 9");
        System.out.println("     Tingkat kesulitan (1-5)       : 3 5 4");
        System.out.println("   Untuk baris sisa hari dan kesulitan, nilai pertama milik mata kuliah pertama, dan seterusnya.");
        System.out.println("4. Periksa ringkasan data, lalu ketik y jika sudah benar.");
        System.out.println("5. Program menampilkan jadwal belajar mulai hari ke-1 (hari ini) sampai sebelum ujian.");
        System.out.println();
        System.out.println("Sisa hari menuju ujian = berapa hari lagi ujiannya (minimal 1).");
        System.out.println("  Contoh: hari ini Senin, ujian Senin depan -> 7");
        System.out.println("          ujian besok -> 1 (hanya bisa belajar hari ini)");
        System.out.println();
        System.out.println("Jenis ujian:");
        System.out.println("  ETS = Evaluasi Tengah Semester (biasanya minggu ke-8)");
        System.out.println("  EAS = Evaluasi Akhir Semester (biasanya minggu ke-16)");
        System.out.println();
        System.out.println("Tingkat kesulitan (menurut penilaianmu sendiri):");
        System.out.println("  1 = sangat mudah");
        System.out.println("  2 = mudah");
        System.out.println("  3 = sedang");
        System.out.println("  4 = sulit");
        System.out.println("  5 = sangat sulit");
        System.out.println();
        System.out.println("Mata kuliah yang lebih sulit, ber-SKS besar, dan ujiannya lebih dekat");
        System.out.println("akan dijadwalkan lebih dulu. Standarnya 2 materi per hari.");
        System.out.println();
        System.out.print("Tekan Enter untuk kembali ke menu...");
        bacaBaris();
    }

    // TABEL + INPUT + JADWAL 
    private static void menuTabelMatkul() {
        MataKuliah[] semua = DataMatkul.semuaMatkul();
        boolean inputSalah = false;

        String jenisUjian;
        MataKuliah[] dipilih;
        while (true) {
            // Tabel selalu ditampilkan (lagi) setiap kali user mengisi data
            tampilkanTabel(semua);
            if (inputSalah) {
                System.out.println();
                System.out.println(">> " + PESAN_SALAH);
            }

            System.out.println();
            System.out.print("Nomor mata kuliah             : ");
            String barisNomor = bacaBaris();
            System.out.print("Jenis ujian (ETS/EAS)         : ");
            String barisUjian = bacaBaris();
            System.out.print("Sisa hari menuju ujian        : ");
            String barisSisaHari = bacaBaris();
            System.out.print("Tingkat kesulitan (1-5)       : ");
            String barisKesulitan = bacaBaris();

            jenisUjian = barisUjian.trim().toUpperCase();
            dipilih = validasiInput(semua, barisNomor, jenisUjian, barisSisaHari, barisKesulitan);
            if (dipilih == null) {
                inputSalah = true;   // kembali ke tabel + tampilkan keterangan salah
                continue;
            }

            tampilkanRingkasan(dipilih, jenisUjian);
            String jawab = tanyaYaTidak("Data sudah benar? (y/n) : ");
            if (jawab.equals("y")) {
                break;
            }
            inputSalah = false;      // user ingin mengisi ulang, kembali ke tabel
        }

        buatDanTampilkanJadwal(dipilih, jenisUjian);
    }

    private static void tampilkanTabel(MataKuliah[] semua) {
        System.out.println();
        System.out.println(GARIS);
        System.out.println("                   TABEL MATA KULIAH");
        System.out.println(GARIS);
        System.out.printf("%-4s| %-66s| %-9s| %s%n", "No", "Mata Kuliah", "Semester", "SKS");
        System.out.println("----+-------------------------------------------------------------------+----------+----");
        for (int i = 0; i < semua.length; i++) {
            MataKuliah mk = semua[i];
            String nama = mk.getNama() + " (" + mk.getSingkatan() + ")";
            if (mk.getMateri("ETS").length == 0 || mk.getMateri("EAS").length == 0) {
                nama = nama + " *";
            }
            System.out.printf("%-4d| %-66s| %-9d| %d%n", mk.getNomor(), nama, mk.getSemester(), mk.getSks());
        }
        System.out.println("* hanya punya materi ETS atau EAS saja");
    }

    private static MataKuliah[] validasiInput(MataKuliah[] semua, String barisNomor, String jenisUjian,
                                              String barisSisaHari, String barisKesulitan) {
        String[] nomor = pecah(barisNomor);
        String[] sisaHari = pecah(barisSisaHari);
        String[] kesulitan = pecah(barisKesulitan);

        // Jenis ujian harus ETS atau EAS
        if (!jenisUjian.equals("ETS") && !jenisUjian.equals("EAS")) {
            return null;
        }
        // Minimal 1 matkul, dan jumlah isian tiap baris harus sama
        if (nomor.length == 0 || sisaHari.length != nomor.length || kesulitan.length != nomor.length) {
            return null;
        }

        MataKuliah[] dipilih = new MataKuliah[nomor.length];

        for (int i = 0; i < nomor.length; i++) {
            int no;
            int sisa;
            int sulit;
            try {
                no = Integer.parseInt(nomor[i]);
                sisa = Integer.parseInt(sisaHari[i]);
                sulit = Integer.parseInt(kesulitan[i]);
            } catch (NumberFormatException e) {
                return null; // bukan angka
            }

            // Nomor harus ada di tabel
            if (no < 1 || no > semua.length) {
                return null;
            }
            MataKuliah mk = semua[no - 1];

            // Tidak boleh memilih matkul yang sama dua kali
            for (int j = 0; j < i; j++) {
                if (dipilih[j] == mk) {
                    return null;
                }
            }
            // Kesulitan 1-5
            if (sulit < 1 || sulit > 5) {
                return null;
            }
            // Sisa hari minimal 1 (ujian paling cepat besok, jadi masih ada 1 hari belajar)
            if (sisa < 1) {
                return null;
            }
            // Materi untuk jenis ujian ini harus sudah tersedia di dataset
            if (mk.getMateri(jenisUjian).length == 0) {
                return null;
            }

            mk.setSisaHari(sisa);
            mk.setKesulitan(sulit);
            dipilih[i] = mk;
        }
        return dipilih;
    }

    private static void tampilkanRingkasan(MataKuliah[] dipilih, String jenisUjian) {
        System.out.println();
        System.out.println("Ringkasan data (" + jenisUjian + "):");
        System.out.printf("%-4s| %-55s| %-4s| %-10s| %s%n", "No", "Mata Kuliah", "SKS", "Sisa hari", "Kesulitan");
        for (int i = 0; i < dipilih.length; i++) {
            MataKuliah mk = dipilih[i];
            System.out.printf("%-4d| %-55s| %-4d| %-10d| %d%n", mk.getNomor(), mk.getNama(), mk.getSks(),
                    mk.getSisaHari(), mk.getKesulitan());
        }
    }

    private static void buatDanTampilkanJadwal(MataKuliah[] dipilih, String jenisUjian) {
        // 1) Hitung skor prioritas lalu urutkan dengan MERGE SORT
        for (int i = 0; i < dipilih.length; i++) {
            dipilih[i].hitungSkor();
        }
        MataKuliah[] urutPrioritas = MergeSort.sort(dipilih);

        // 2) Urutkan materi tiap matkul dengan GRAPH + TOPOLOGICAL SORT
        for (int i = 0; i < urutPrioritas.length; i++) {
            MataKuliah mk = urutPrioritas[i];
            try {
                GrafPrasyarat graf = new GrafPrasyarat(mk.getMateri(jenisUjian));
                mk.setUrutanMateri(graf.topologicalSort());
            } catch (IllegalStateException e) {
                // Hanya terjadi kalau dataset salah (prasyarat tidak ada / melingkar)
                System.out.println("Data materi " + mk.getNama() + " bermasalah: " + e.getMessage());
                return;
            }
        }

        // 3) Bagi materi ke hari-hari belajar
        Penjadwal penjadwal = new Penjadwal();
        HariBelajar[] jadwal = penjadwal.buatJadwal(urutPrioritas);

        // 4) Tampilkan
        System.out.println();
        System.out.println("=== JADWAL BELAJAR ===");
        if (penjadwal.getMateriPerHari() > Penjadwal.MATERI_PER_HARI_STANDAR) {
            System.out.println("Perhatian: waktu menuju ujian sangat dekat,");
            System.out.println("jadwal disesuaikan menjadi " + penjadwal.getMateriPerHari() + " materi per hari.");
        }
        System.out.println();
        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("Hari ke-%-3d: %s%n", jadwal[i].getHariKe(), jadwal[i].teksMateri());
        }
        System.out.println();
        System.out.println("Hari ke-1 = hari ini. Harap simpan jadwal ini di kalender Anda.");
        System.out.println();
        System.out.print("Tekan Enter untuk kembali ke menu...");
        bacaBaris();
    }

    private static String[] pecah(String baris) {
        String rapi = baris.trim();
        if (rapi.isEmpty()) {
            return new String[0];
        }
        return rapi.split("\\s+");
    }

    private static String tanyaYaTidak(String pertanyaan) {
        while (true) {
            System.out.print(pertanyaan);
            String jawab = bacaBaris().trim().toLowerCase();
            if (jawab.equals("y") || jawab.equals("n")) {
                return jawab;
            }
            System.out.println(PESAN_SALAH);
        }
    }

    private static String bacaBaris() {
        if (!input.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return input.nextLine().trim();
    }
}