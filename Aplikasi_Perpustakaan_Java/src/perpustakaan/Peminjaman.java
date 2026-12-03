package perpustakaan;

public class Peminjaman {
    private static int nomorBerikutnya = 1; 
    private int idPeminjaman;
    private Buku buku;
    private Anggota anggota;
    private boolean sudahDikembalikan;

    public Peminjaman(Buku buku, Anggota anggota) {
        this.idPeminjaman = nomorBerikutnya++;
        this.buku = buku;
        this.anggota = anggota;
        this.sudahDikembalikan = false;
    }

    public int getIdPeminjaman() { return idPeminjaman; }
    public Buku getBuku() { return buku; }
    public Anggota getAnggota() { return anggota; }
    public boolean isSudahDikembalikan() { return sudahDikembalikan; }

    public void tandaiDikembalikan() {
        sudahDikembalikan = true;
    }

    public static int getNomorBerikutnya() {
        return nomorBerikutnya;
    }

    @Override
    public String toString() {
        String status = sudahDikembalikan ? "Sudah kembali" : "Dipinjam";
        return "ID Pinjam: " + idPeminjaman
                + " | Buku: " + buku.getJudul()
                + " | Anggota: " + anggota.getNama()
                + " | Status: " + status;
    }
}
