
public class MataKuliah {
    // data dari dataset 
    private int nomor;
    private String singkatan;
    private String nama;
    private int semester;
    private int sks;
    private Materi[] materiETS;
    private Materi[] materiEAS;

    private int sisaHari;        // berapa hari lagi ujiannya (diisi user)
    private int kesulitan;
    private double skor;
    private String[] urutanMateri; // hasil Topological Sort

    public MataKuliah(int nomor, String singkatan, String nama, int semester, int sks) {
        this.nomor = nomor;
        this.singkatan = singkatan;
        this.nama = nama;
        this.semester = semester;
        this.sks = sks;
        this.materiETS = new Materi[0];
        this.materiEAS = new Materi[0];
        this.urutanMateri = new String[0];
    }

    public Materi[] getMateri(String jenisUjian) {
        if (jenisUjian.equals("ETS")) {
            return materiETS;
        }
        return materiEAS;
    }

    public void hitungSkor() {
        skor = (double) (kesulitan * sks) / sisaHari;
    }

    public int getNomor() { 
        return nomor; 
    }
    public String getSingkatan() { 
        return singkatan; 
    }
    public String getNama() { 
        return nama; 
    }
    public int getSemester() {
        return semester; 
    }
    public int getSks() {
         return sks; 
        }

    public void setMateriETS(Materi[] materi) { 
        this.materiETS = materi; 
    }
    public void setMateriEAS(Materi[] materi) { 
        this.materiEAS = materi; 
    }

    public int getSisaHari() { 
        return sisaHari; 
    }
    public void setSisaHari(int sisaHari) { 
        this.sisaHari = sisaHari; 
    }

    public int getKesulitan() { 
        return kesulitan; 
    }
    public void setKesulitan(int kesulitan) { 
        this.kesulitan = kesulitan; 
    }

    public double getSkor() { 
        return skor; 
    }

    public String[] getUrutanMateri() { 
        return urutanMateri; 
    }
    public void setUrutanMateri(String[] urutanMateri) { 
        this.urutanMateri = urutanMateri; 
    }
}
