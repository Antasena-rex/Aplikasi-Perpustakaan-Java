package perpustakaan;

public class Buku {
    private int id;
    private String judul;
    private String penulis;
    private int stok;

   
    public Buku(int id, String judul, String penulis, int stok) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    
    public Buku(int id, String judul, String penulis) {
        this(id, judul, penulis, 1);
    }

    public int getId() { return id; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getStok() { return stok; }

    public boolean kurangiStok() {
        if (stok > 0) {
            stok--;
            return true;
        } else {
            return false;
        }
    }

    public void tambahStok() {
        stok++;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + judul
                + " | Penulis: " + penulis + " | Stok: " + stok;
    }
}
