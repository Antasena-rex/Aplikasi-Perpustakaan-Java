package perpustakaan;

public class Anggota extends Pengguna {
    private int jumlahPinjaman;

    public Anggota(int id, String nama) {
        super(id, nama); 
        this.jumlahPinjaman = 0;
    }

    public void tambahPinjaman() {
        jumlahPinjaman++;
    }

    public void kurangiPinjaman() {
        if (jumlahPinjaman > 0) {
            jumlahPinjaman--;
        }
    }

    public int getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    @Override
    public void tampilkanIdentitas() {
        System.out.println("ID Anggota: " + id
                + " | Nama: " + nama
                + " | Buku dipinjam: " + jumlahPinjaman);
    }
}
