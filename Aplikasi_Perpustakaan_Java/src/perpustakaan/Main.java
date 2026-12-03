package perpustakaan;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final Perpustakaan perpustakaan = new Perpustakaan();

    public static void main(String[] args) {
        isiDataAwal();

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenu();
            int pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahBuku();
                    break;
                case 2:
                    perpustakaan.tampilkanSemuaBuku();
                    break;
                case 3:
                    perpustakaan.tampilkanBukuTersedia();
                    break;
                case 4:
                    tambahAnggota();
                    break;
                case 5:
                    perpustakaan.tampilkanAnggota();
                    break;
                case 6:
                    int idBuku = bacaAngka("Masukkan ID buku: ");
                    int idAnggota = bacaAngka("Masukkan ID anggota: ");
                    perpustakaan.pinjamBuku(idBuku, idAnggota);
                    break;
                case 7:
                    int idTransaksi = bacaAngka("Masukkan ID peminjaman: ");
                    perpustakaan.kembalikanBuku(idTransaksi);
                    break;
                case 8:
                    perpustakaan.tampilkanPeminjaman();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
        input.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n===== SISTEM MANAJEMEN PERPUSTAKAAN =====");
        System.out.println("1. Tambah buku");
        System.out.println("2. Tampilkan semua buku");
        System.out.println("3. Tampilkan buku tersedia");
        System.out.println("4. Daftarkan anggota");
        System.out.println("5. Tampilkan anggota");
        System.out.println("6. Pinjam buku");
        System.out.println("7. Kembalikan buku");
        System.out.println("8. Riwayat peminjaman");
        System.out.println("0. Keluar");
    }

    private static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine();
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka. Coba lagi.");
            }
        }
    }

    private static void tambahBuku() {
        int id = bacaAngka("ID buku: ");
        System.out.print("Judul buku: ");
        String judul = input.nextLine();
        System.out.print("Penulis: ");
        String penulis = input.nextLine();
        int stok = bacaAngka("Stok: ");

        if (stok < 0) {
            System.out.println("Stok tidak boleh negatif.");
            return;
        }
        perpustakaan.tambahBuku(new Buku(id, judul, penulis, stok));
    }

    private static void tambahAnggota() {
        int id = bacaAngka("ID anggota: ");
        System.out.print("Nama anggota: ");
        String nama = input.nextLine();
        if (nama.isBlank()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }
        perpustakaan.tambahAnggota(new Anggota(id, nama));
    }

    private static void isiDataAwal() {
        perpustakaan.tambahBuku(new Buku(101, "Laskar Pelangi", "Andrea Hirata", 3));
        perpustakaan.tambahBuku(new Buku(102, "Bumi", "Tere Liye", 2));
        perpustakaan.tambahAnggota(new Anggota(1, "Andi"));
        perpustakaan.tambahAnggota(new Anggota(2, "Siti"));
    }
}
