package smt2.CaseMethod2;
import java.util.Scanner;

// ==================== CLASS PEMBELI ====================
// Class ini merepresentasikan satu node pada Double Linked List antrian pembeli
class Pembeli {
    int noAntrian;
    String namaPembeli;
    String noHp;
    Pembeli prev; // pointer ke node pembeli sebelumnya (DLL)
    Pembeli next; // pointer ke node pembeli berikutnya (DLL)

    // Konstruktor untuk membuat objek pembeli baru
    Pembeli(int noAntrian, String namaPembeli, String noHp) {
        this.noAntrian   = noAntrian;
        this.namaPembeli = namaPembeli;
        this.noHp        = noHp;
        this.prev        = null;
        this.next        = null;
    }
}

// ==================== CLASS PESANAN ====================
// Class ini merepresentasikan satu node pada Double Linked List pesanan
class Pesanan {
    int kodePesanan;
    String namaPesanan;
    int harga;
    String namaPembeli; // referensi nama pembeli meski node antrian sudah dihapus
    Pesanan prev; // pointer ke node pesanan sebelumnya (DLL)
    Pesanan next; // pointer ke node pesanan berikutnya (DLL)

    // Konstruktor untuk membuat objek pesanan baru
    Pesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga       = harga;
        this.namaPembeli = namaPembeli;
        this.prev        = null;
        this.next        = null;
    }
}

// ==================== DLL ANTRIAN PEMBELI ====================
// Class ini mengelola Double Linked List untuk antrian pembeli
class AntrianDLL {
    Pembeli head;    // node paling depan antrian
    Pembeli tail;    // node paling belakang antrian
    int counter;     // penghitung untuk nomor antrian otomatis

    AntrianDLL() {
        head    = null;
        tail    = null;
        counter = 0;
    }

    // Menambahkan pembeli baru ke ekor (tail) antrian
    void tambahAntrian(String namaPembeli, String noHp) {
        counter++; // nomor antrian otomatis, tidak pernah reset
        Pembeli baru = new Pembeli(counter, namaPembeli, noHp);
        if (head == null) {
            // Jika antrian kosong, node baru menjadi head sekaligus tail
            head = baru;
            tail = baru;
        } else {
            // Sambungkan node baru ke tail yang ada
            tail.next = baru;
            baru.prev = tail;
            tail      = baru;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + counter);
    }

    // Mencetak seluruh antrian yang masih aktif dari head ke tail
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
            System.out.printf("%-12d %-20s %s%n",
                current.noAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
    }

    // Menghapus node antrian berdasarkan noAntrian, mengembalikan nama pembeli
    String hapusAntrian(int noAntrian) {
        if (head == null) return null;
        Pembeli current = head;
        while (current != null) {
            if (current.noAntrian == noAntrian) {
                String nama = current.namaPembeli;
                // Putuskan sambungan node dari linked list
                if (current.prev != null)
                    current.prev.next = current.next;
                else
                    head = current.next; // node yang dihapus adalah head
                if (current.next != null)
                    current.next.prev = current.prev;
                else
                    tail = current.prev; // node yang dihapus adalah tail
                return nama;
            }
            current = current.next;
        }
        return null; // noAntrian tidak ditemukan
    }

    boolean isEmpty() {
        return head == null;
    }
}

// ==================== DLL PESANAN ====================
// Class ini mengelola Double Linked List untuk daftar pesanan
class PesananDLL {
    Pesanan head; // node pesanan paling depan
    Pesanan tail; // node pesanan paling belakang

    PesananDLL() {
        head = null;
        tail = null;
    }

    // Menambahkan pesanan baru ke ekor (tail) linked list pesanan
    void tambahPesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        Pesanan baru = new Pesanan(kodePesanan, namaPesanan, harga, namaPembeli);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail      = baru;
        }
    }

    // [DIMODIFIKASI] Helper: menukar isi data dua node tanpa mengubah pointer
    // Dipisah menjadi method tersendiri agar bisa digunakan oleh kedua sorting
    private void swapData(Pesanan a, Pesanan b) {
        int    tmpKode    = a.kodePesanan;
        String tmpNama    = a.namaPesanan;
        int    tmpHarga   = a.harga;
        String tmpPembeli = a.namaPembeli;

        a.kodePesanan  = b.kodePesanan;
        a.namaPesanan  = b.namaPesanan;
        a.harga        = b.harga;
        a.namaPembeli  = b.namaPembeli;

        b.kodePesanan  = tmpKode;
        b.namaPesanan  = tmpNama;
        b.harga        = tmpHarga;
        b.namaPembeli  = tmpPembeli;
    }

    // [DIPERTAHANKAN] Bubble Sort manual: urut nama pesanan A -> Z
    // Menggunakan compareToIgnoreCase agar tidak case-sensitive
    void sortByNama() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Pesanan current = head;
            while (current.next != null) {
                // Jika nama current lebih besar dari next, tukar datanya
                if (current.namaPesanan.compareToIgnoreCase(current.next.namaPesanan) > 0) {
                    swapData(current, current.next);
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped); // ulangi sampai tidak ada pertukaran
    }

    // [DITAMBAHKAN] Bubble Sort manual: urut harga termahal -> termurah (descending)
    // Logika sama dengan sortByNama namun kondisi swap berdasarkan nilai harga
    void sortByHargaDesc() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Pesanan current = head;
            while (current.next != null) {
                // Jika harga current LEBIH KECIL dari next, tukar (agar besar di depan)
                if (current.harga < current.next.harga) {
                    swapData(current, current.next);
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped); // ulangi sampai tidak ada pertukaran
    }

    // [DITAMBAHKAN] Mencetak tabel laporan pesanan setelah proses sorting
    // Parameter judulMode digunakan untuk menampilkan header sesuai mode yang dipilih
    private void cetakTabel(String judulMode) {
        System.out.println("==========================================");
        System.out.println("LAPORAN PESANAN (" + judulMode + ")");
        System.out.println("==========================================");
        System.out.printf("%-15s %-20s %s%n", "Kode Pesanan", "Nama Pesanan", "Harga");
        System.out.println("------------------------------------------");
        int total = 0;
        Pesanan current = head;
        while (current != null) {
            System.out.printf("%-15d %-20s Rp %d%n",
                current.kodePesanan, current.namaPesanan, current.harga);
            total += current.harga; // akumulasi total pendapatan
            current = current.next;
        }
        System.out.println("------------------------------------------");
        System.out.println("Total Pendapatan : Rp " + total);
        System.out.println("==========================================");
    }

    // [DITAMBAHKAN] Sub-menu laporan pesanan dengan dua pilihan mode tampilan:
    // Mode 1: urut nama A-Z menggunakan sortByNama()
    // Mode 2: urut harga termahal ke termurah menggunakan sortByHargaDesc()
    void menuLaporan(Scanner sc) {
        if (head == null) {
            System.out.println("Belum ada pesanan yang masuk.");
            return;
        }
        // Tampilkan sub-menu pilihan mode laporan
        System.out.println("==========================================");
        System.out.println("  PILIH MODE LAPORAN PESANAN");
        System.out.println("==========================================");
        System.out.println("  1. Urut Nama Pesanan (A - Z)");
        System.out.println("  2. Urut Harga (Termahal ke Termurah)");
        System.out.println("  0. Kembali ke Menu Utama");
        System.out.println("==========================================");
        System.out.print("Pilih mode : ");
        int mode = sc.nextInt();
        sc.nextLine();

        switch (mode) {
            case 1:
                // Panggil sorting berdasarkan nama lalu cetak tabel
                sortByNama();
                cetakTabel("URUT NAMA A-Z");
                break;
            case 2:
                // Panggil sorting berdasarkan harga descending lalu cetak tabel
                sortByHargaDesc();
                cetakTabel("URUT HARGA TERMAHAL");
                break;
            case 0:
                System.out.println("Kembali ke menu utama.");
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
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
        AntrianDLL antrian       = new AntrianDLL();
        PesananDLL daftarPesanan = new PesananDLL();

        // [DIMODIFIKASI] Pre-load minimal 4 data pembeli dummy via konstruktor
        // sesuai petunjuk: "minimal 4 data pembeli diinput langsung melalui konstruktor"
        antrian.tambahAntrian("Ainra",  "08224500000");
        antrian.tambahAntrian("Danra",  "08224511111");
        antrian.tambahAntrian("Sanri",  "08224522222");
        antrian.tambahAntrian("Vania",  "08422234556"); // [DITAMBAHKAN] pembeli ke-4

        // [DITAMBAHKAN] Pre-load data pesanan dummy untuk keperluan demonstrasi laporan
        // Data ini merepresentasikan pesanan yang sudah diproses sebelumnya
        daftarPesanan.tambahPesanan(101, "Nasi Goreng",  25000, "Ainra");
        daftarPesanan.tambahPesanan(102, "Es Teler",      5000, "Danra");
        daftarPesanan.tambahPesanan(103, "Mie Ayam",     15000, "Sanri");
        daftarPesanan.tambahPesanan(104, "Es Degan",      6000, "Vania");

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

                    if (antrian.head != null) {
                        int noAntrian      = antrian.head.noAntrian;
                        String namaPembeli = antrian.hapusAntrian(noAntrian);
                        if (namaPembeli != null) {
                            daftarPesanan.tambahPesanan(kode, namaPesanan, harga, namaPembeli);
                            System.out.println(namaPembeli + " telah memesan " + namaPesanan);
                        }
                    }
                    break;

                case 4:
                    // [DIMODIFIKASI] Memanggil sub-menu laporan pengganti laporanPesanan() langsung
                    daftarPesanan.menuLaporan(sc);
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