public class DataMatkul {
    public static final int JUMLAH_MATKUL = 11;

    public static MataKuliah[] semuaMatkul() {
        MataKuliah[] daftar = new MataKuliah[JUMLAH_MATKUL];
        MataKuliah mk;

        // smt2
        mk = new MataKuliah(1, "MPB", "Manajemen Proses Bisnis", 2, 4);
        mk.setMateriETS(berurutan(
                "Identifikasi Proses Bisnis",
                "Dasar-Dasar Pemodelan Proses Bisnis",
                "Pemodelan Proses Bisnis Lanjut",
                "Process Discovery"));
        mk.setMateriEAS(berurutan(
                "Analisis Kualitatif",
                "DAR - Redesign"));
        daftar[0] = mk;

        mk = new MataKuliah(2, "Pemdas", "Pemrograman Dasar", 2, 3);
        mk.setMateriETS(berurutan(
                "Kontrol Alur Program",
                "Pengenalan Java dan Struktur Program",
                "Variabel dan Tipe Data",
                "Operator dalam Java",
                "Fungsi (Methods)",
                "Array dan Pengolahan Data",
                "String dan Pengolahannya"));
        mk.setMateriEAS(berurutan(
                "Pemrograman Berorientasi Objek (OOP)",
                "Exception Handling",
                "Fungsi Rekursif",
                "Input/Output dan File Handling",
                "Algoritma Pencarian dan Pengurutan",
                "Studi Kasus: Magic Square",
                "Studi Kasus: Coin Change"));
        daftar[1] = mk;

        mk = new MataKuliah(3, "SBD", "Sistem Basis Data", 2, 4);
        mk.setMateriETS(berurutan(
                "Normalisasi (Normalization)",
                "Physical Database Design"));

        mk.setMateriEAS(new Materi[] {
                new Materi("Aljabar Relasional", new String[0]),
                new Materi("Relational Calculus", new String[] { "Aljabar Relasional" }),
                new Materi("SQL DDL (Data Definition Language)", new String[0]),
                new Materi("SQL DML (Data Manipulation Language)",
                        new String[] { "Aljabar Relasional", "SQL DDL (Data Definition Language)" }),
                new Materi("Advanced SQL dan Trigger", new String[] { "SQL DML (Data Manipulation Language)" })
        });
        daftar[2] = mk;

        mk = new MataKuliah(4, "Statprob", "Statistika dan Probabilistik untuk Teknologi Informasi", 2, 4);
        mk.setMateriETS(berurutan(
                "Introduction to Probability and Statistics for Information Technology",
                "Statistics Basic Terminology and Descriptive Statistics",
                "Descriptive Statistics",
                "Introduction to R and Exploratory Data Analysis Using R",
                "Data Dispersion"));

        mk.setMateriEAS(new Materi[] {
                new Materi("Statistika Deskriptif 2", new String[0]),
                new Materi("Sampling Methods", new String[0]),
                new Materi("Distribusi Diskret", new String[] { "Statistika Deskriptif 2" }),
                new Materi("Distribusi Kontinu", new String[] { "Statistika Deskriptif 2" }),
                new Materi("Uji Validitas dan Reliabilitas", new String[] { "Data Processing" }),
                new Materi("Distribusi Sampling",
                        new String[] { "Sampling Methods", "Distribusi Diskret", "Distribusi Kontinu" }),
                new Materi("Confidence Interval", new String[] { "Distribusi Sampling" }),
                new Materi("Data Processing", new String[] { "Statistika Deskriptif 2" }),
                new Materi("Hypothesis Testing 1 Sample", new String[] { "Confidence Interval" }),
                new Materi("Structural Equation Model",
                        new String[] { "Uji Validitas dan Reliabilitas", "Hypothesis Testing 2 Sample" }),
                new Materi("Hypothesis Testing 2 Sample", new String[] { "Hypothesis Testing 1 Sample" })
        });
        daftar[3] = mk;

        mk = new MataKuliah(5, "RKPL", "Rekayasa Kebutuhan Perangkat Lunak", 2, 3);
        mk.setMateriETS(berurutan(
                "Introduction to Software Engineering and Requirement Engineering",
                "Role of System Analyst in Requirement Engineering",
                "Software Development Life Cycle (SDLC)",
                "Types of Software Requirements",
                "Metrics for Functional and Non-Functional Requirements",
                "Requirement Engineering Processes",
                "Requirements Elicitation",
                "Use Case Diagram"));
        mk.setMateriEAS(berurutan(
                "Minimum Viable Product (MVP)",
                "Software Requirements Specification"));
        daftar[4] = mk;


        // smt3
        mk = new MataKuliah(6, "ABD", "Administrasi Basis Data", 3, 3);
        mk.setMateriETS(berurutan(
                "DBeaver / Studi Kasus: Desain DB",
                "User Login, Role",
                "Connect ke Server",
                "PL/pgSQL",
                "Function",
                "Trigger / Stored Procedure"));
        mk.setMateriEAS(berurutan(
                "Backup and Restore, Database Tuning, Performance Problem and Database Tuning Concept",
                "Indexing",
                "Query Tuning"));
        daftar[5] = mk;

        mk = new MataKuliah(7, "ASD", "Algoritma dan Struktur Data", 3, 4);
        mk.setMateriETS(berurutan(
                "Introduction to Algorithm and Data Structures",
                "Advanced OOP",
                "Abstract Data Types",
                "Advanced Object-Oriented Programming",
                "List, Stack, dan Queue",
                "Sets and Maps",
                "List, Stack, Queue, Set, Map"));

        mk.setMateriEAS(new Materi[] {
                new Materi("Introduction to Algorithm Analysis", new String[0]),
                new Materi("Sorting Algorithms", new String[] { "Introduction to Algorithm Analysis" }),
                new Materi("Searching and Sorting", new String[] { "Introduction to Algorithm Analysis" }),
                new Materi("Graph and Tree Algorithms", new String[] { "Sorting Algorithms", "Searching and Sorting" })
        });
        daftar[6] = mk;

        mk = new MataKuliah(8, "ADD", "Analitika Data dan Diagnostik", 3, 3);
        mk.setMateriETS(berurutan(
                "Storytelling with Data",
                "Analitika Deskriptif",
                "Data Storytelling 2: Choosing an Appropriate Visual",
                "Data Storytelling 3: Eliminate Clutter",
                "Data Storytelling 4: Focus Audience Attention"));
        mk.setMateriEAS(berurutan(
                "Data Storytelling 5: Think like a Designer",
                "Data Storytelling 6: Tell a Story"));
        daftar[7] = mk;

        mk = new MataKuliah(9, "MPT", "Manajemen Proyek Tangkas", 3, 3);
        mk.setMateriETS(berurutan(
                "Agile Framework",
                "Agile Approaches",
                "Scrum",
                "Agile Manifesto",
                "Perbandingan Framework"));
        mk.setMateriEAS(berurutan());   // tidak ada materi EAS
        daftar[8] = mk;

        mk = new MataKuliah(10, "RO", "Riset Operasi", 3, 3);
        mk.setMateriETS(berurutan(
                "Pemodelan",
                "Analisa Post Optimal",
                "Metode Grafis",
                "Metode Simpleks"));

        mk.setMateriEAS(new Materi[] {
                new Materi("Model Dual", new String[0]),
                new Materi("Analisa Sensitivitas", new String[] { "Model Dual" }),
                new Materi("Pemodelan (Primal dan Dual)", new String[] { "Analisa Sensitivitas" }),
                new Materi("Solusi Model (Manual dan QM)", new String[] { "Pemodelan (Primal dan Dual)" }),
                new Materi("Model Transportasi", new String[] { "Solusi Model (Manual dan QM)" }),
                new Materi("Model Penugasan", new String[] { "Solusi Model (Manual dan QM)" }),
                new Materi("Pemrograman Integer", new String[] { "Solusi Model (Manual dan QM)" })
        });
        daftar[9] = mk;

        mk = new MataKuliah(11, "SE", "Sistem Enterprise", 3, 4);
        mk.setMateriETS(berurutan(
                "Pendahuluan Sistem Enterprise",
                "Integrasi Sistem dan Arsitektur ERP",
                "Tipe-tipe Perusahaan",
                "Proses Bisnis Utama ERP",
                "Modul Sales, PoS, dan Purchase Odoo"));
        mk.setMateriEAS(berurutan(
                "SCM",
                "SI/TI dalam SCM",
                "Pengantar dan Teknologi CRM",
                "Modul SD",
                "Modul MM",
                "Modul PP"));
        daftar[10] = mk;

        return daftar;
    }

    private static Materi[] berurutan(String... namaMateri) {
        Materi[] hasil = new Materi[namaMateri.length];
        for (int i = 0; i < namaMateri.length; i++) {
            if (i == 0) {
                hasil[i] = new Materi(namaMateri[i], new String[0]);   // materi pertama: tanpa prasyarat
            } else {
                hasil[i] = new Materi(namaMateri[i], new String[] { namaMateri[i - 1] });
            }
        }
        return hasil;
    }
}
