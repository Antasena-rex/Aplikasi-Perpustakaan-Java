package perpustakaan;


public class Pengguna {
    protected int id;
    protected String nama;

    public Pengguna(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public void tampilkanIdentitas() {
        System.out.println("ID: " + id + " | Nama: " + nama);
    }

    public String getNama() {
        return nama;
    }
}
