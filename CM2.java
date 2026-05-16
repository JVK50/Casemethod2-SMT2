package smt2.CaseMethod2;

import java.util.Scanner;

// ==================== CLASS PEMBELI ====================
class Pembeli {
    int noAntrian;
    String namaPembeli;
    String noHp;
    Pembeli prev;
    Pembeli next;

    Pembeli(int noAntrian, String namaPembeli, String noHp) {
        this.noAntrian = noAntrian;
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
        this.prev = null;
        this.next = null;
    }
}

// ==================== CLASS PESANAN ====================
class Pesanan {
    int kodePesanan;
    String namaPesanan;
    int harga;
    String namaPembeli;
    Pesanan prev;
    Pesanan next;

    Pesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
        this.namaPembeli = namaPembeli;
        this.prev = null;
        this.next = null;
    }
}

// ==================== DLL ANTRIAN PEMBELI ====================
class AntrianDLL {
    Pembeli head;
    Pembeli tail;
    int counter;

    AntrianDLL() {
        head = null;
        tail = null;
        counter = 0;
    }

    void tambahAntrian(String namaPembeli, String noHp) {
        counter++;
        Pembeli baru = new Pembeli(counter, namaPembeli, noHp);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + counter);
    }

    void cetakAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("==============================");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("==============================");
        System.out.printf("%-12s %-20s %s%n", "No Antrian", "Nama", "No HP");
        Pembeli current = head;
        while (current != null) {
            System.out.printf("%-12d %-20s %s%n", current.noAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
    }

    // Hapus berdasarkan noAntrian, return nama pembeli atau null jika tidak ada
    String hapusAntrian(int noAntrian) {
        if (head == null) {
            return null;
        }
        Pembeli current = head;
        while (current != null) {
            if (current.noAntrian == noAntrian) {
                String nama = current.namaPembeli;
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
                return nama;
            }
            current = current.next;
        }
        return null;
    }

    boolean isEmpty() {
        return head == null;
    }
}

// ==================== DLL PESANAN ====================
class PesananDLL {
    Pesanan head;
    Pesanan tail;

    PesananDLL() {
        head = null;
        tail = null;
    }

    void tambahPesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        Pesanan baru = new Pesanan(kodePesanan, namaPesanan, harga, namaPembeli);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
    }

    // Bubble sort manual berdasarkan nama pesanan (ascending)
    void sortByNama() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Pesanan current = head;
            while (current.next != null) {
                if (current.namaPesanan.compareToIgnoreCase(current.next.namaPesanan) > 0) {
                    // Swap data (bukan node)
                    int tmpKode = current.kodePesanan;
                    String tmpNama = current.namaPesanan;
                    int tmpHarga = current.harga;
                    String tmpPembeli = current.namaPembeli;

                    current.kodePesanan = current.next.kodePesanan;
                    current.namaPesanan = current.next.namaPesanan;
                    current.harga = current.next.harga;
                    current.namaPembeli = current.next.namaPembeli;

                    current.next.kodePesanan = tmpKode;
                    current.next.namaPesanan = tmpNama;
                    current.next.harga = tmpHarga;
                    current.next.namaPembeli = tmpPembeli;

                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    void laporanPesanan() {
        if (head == null) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        sortByNama();
        System.out.println("======================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("======================================");
        System.out.printf("%-15s %-20s %s%n", "Kode Pesanan", "Nama Pesanan", "Harga");
        int total = 0;
        Pesanan current = head;
        while (current != null) {
            System.out.printf("%-15d %-20s %d%n", current.kodePesanan, current.namaPesanan, current.harga);
            total += current.harga;
            current = current.next;
        }
        System.out.println("--------------------------------------");
        System.out.println("Total Pendapatan: " + total);
    }

    boolean isEmpty() {
        return head == null;
    }
}

// ==================== MAIN ====================
public class CM2 {

    static void tampilkanMenu() {
        System.out.println("==============================");
        System.out.println("SISTEM ANTRIAN ROYAL DELISH");
        System.out.println("==============================");
        System.out.println("1. Tambah Antrian");
        System.out.println("2. Cetak Antrian");
        System.out.println("3. Hapus Antrian dan Pesan");
        System.out.println("4. Laporan Pesanan");
        System.out.println("0. Keluar");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianDLL antrian = new AntrianDLL();
        PesananDLL daftarPesanan = new PesananDLL();

        // Pre-load data sesuai instruksi jobsheet (menggunakan konstruktor, bukan keyboard)
        antrian.tambahAntrian("Ainra", "08224500000");
        antrian.tambahAntrian("Danra", "08224511111");
        antrian.tambahAntrian("Sanri", "08224522222");

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu : ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();
                    System.out.print("No HP        : ");
                    String noHp = sc.nextLine();
                    antrian.tambahAntrian(nama, noHp);
                    break;

                case 2:
                    antrian.cetakAntrian();
                    break;

                case 3:
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong.");
                        break;
                    }
                    System.out.print("Kode Pesanan : ");
                    int kode = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nama Pesanan : ");
                    String namaPesanan = sc.nextLine();
                    System.out.print("Harga        : ");
                    int harga = sc.nextInt();
                    sc.nextLine();

                    // Hapus antrian terdepan (FIFO) — nomor antrian terkecil di head
                    if (antrian.head != null) {
                        int noAntrian = antrian.head.noAntrian;
                        String namaPembeli = antrian.hapusAntrian(noAntrian);
                        if (namaPembeli != null) {
                            daftarPesanan.tambahPesanan(kode, namaPesanan, harga, namaPembeli);
                            System.out.println(namaPembeli + " telah memesan " + namaPesanan);
                        }
                    }
                    break;

                case 4:
                    daftarPesanan.laporanPesanan();
                    break;

                case 0:
                    System.out.println("Keluar dari sistem. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}