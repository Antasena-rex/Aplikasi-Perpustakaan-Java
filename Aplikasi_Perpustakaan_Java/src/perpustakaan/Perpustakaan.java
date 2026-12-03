package perpustakaan;

import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();
    private ArrayList<Anggota> daftarAnggota = new ArrayList<>();
    private ArrayList<Peminjaman> daftarPeminjaman = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        System.out.println("Buku berhasil ditambahkan.");
    }

    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.add(anggota);
        System.out.println("Anggota berhasil didaftarkan.");
    }


    public Buku cariBuku(int id) {
        for (Buku buku : daftarBuku) {
            if (buku.getId() == id) return buku;
        }
        return null;
    }

    public Buku cariBuku(String judul) {
        for (Buku buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) return buku;
        }
        return null;
    }

    public Anggota cariAnggota(int id) {
        for (Anggota anggota : daftarAnggota) {
            if (anggota.id == id) return anggota;
        }
        return null;
    }

    public void tampilkanSemuaBuku() {
        System.out.println("\n--- DAFTAR BUKU ---");
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
            return;
        }
        for (Buku buku : daftarBuku) {
            System.out.println(buku);
        }
    }

    public void tampilkanBukuTersedia() {
        System.out.println("\n--- BUKU TERSEDIA ---");
        for (Buku buku : daftarBuku) {
            if (buku.getStok() <= 0) {
                continue; // Lewati iterasi jika stok habis.
            }
            System.out.println(buku);
        }
    }

    public void tampilkanAnggota() {
        System.out.println("\n--- DAFTAR ANGGOTA ---");
        for (Anggota anggota : daftarAnggota) {
            anggota.tampilkanIdentitas();
        }
    }

    public void pinjamBuku(int idBuku, int idAnggota) {
        Buku buku = cariBuku(idBuku);
        Anggota anggota = cariAnggota(idAnggota);

        if (buku == null || anggota == null) {
            System.out.println("Buku atau anggota tidak ditemukan.");
        } else if (buku.getStok() <= 0) {
            System.out.println("Stok buku sedang habis.");
        } else {
            buku.kurangiStok();
            anggota.tambahPinjaman();
            Peminjaman transaksi = new Peminjaman(buku, anggota);
            daftarPeminjaman.add(transaksi);
            System.out.println("Peminjaman berhasil. " + transaksi);
        }
    }

    public void kembalikanBuku(int idPeminjaman) {
        for (Peminjaman transaksi : daftarPeminjaman) {
            if (transaksi.getIdPeminjaman() == idPeminjaman
                    && !transaksi.isSudahDikembalikan()) {
                transaksi.tandaiDikembalikan();
                transaksi.getBuku().tambahStok();
                transaksi.getAnggota().kurangiPinjaman();
                System.out.println("Buku berhasil dikembalikan.");
                return;
            }
        }
        System.out.println("Transaksi aktif tidak ditemukan.");
    }

    public void tampilkanPeminjaman() {
        System.out.println("\n--- RIWAYAT PEMINJAMAN ---");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        for (Peminjaman transaksi : daftarPeminjaman) {
            System.out.println(transaksi);
        }
    }
}
