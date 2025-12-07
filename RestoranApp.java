import java.io.*;
import java.util.*;

// 1. KELAS ABSTRAK: MenuItem [cite: 48]
abstract class MenuItem {
    // Encapsulation: Atribut private 
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    // Metode abstrak untuk Polymorphism [cite: 49, 93]
    public abstract void tampilMenu();
}

// 2. KELAS TURUNAN: Makanan [cite: 53, 56]
class Makanan extends MenuItem {
    private String jenisMakanan; // Atribut tambahan

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }

    @Override
    public void tampilMenu() {
        System.out.println("Makanan: " + getNama() + " | Harga: Rp" + getHarga() + " | Jenis: " + jenisMakanan);
    }
}

// 2. KELAS TURUNAN: Minuman [cite: 53, 56]
class Minuman extends MenuItem {
    private String jenisMinuman; // Atribut tambahan

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() { return jenisMinuman; }

    @Override
    public void tampilMenu() {
        System.out.println("Minuman: " + getNama() + " | Harga: Rp" + getHarga() + " | Jenis: " + jenisMinuman);
    }
}

// 2. KELAS TURUNAN: Diskon [cite: 53, 63]
class Diskon extends MenuItem {
    private double besarDiskon; // Atribut diskon

    public Diskon(String nama, double besarDiskon) {
        super(nama, 0, "Diskon"); // Harga 0 karena ini pengurangan
        this.besarDiskon = besarDiskon;
    }

    public double getBesarDiskon() { return besarDiskon; }

    @Override
    public void tampilMenu() {
        System.out.println("Promo: " + getNama() + " | Potongan: Rp" + besarDiskon);
    }
}

// KELAS UTAMA APLIKASI
public class RestoranApp {
    // ArrayList untuk menyimpan menu dan pesanan [cite: 65, 66, 68]
    private static ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private static ArrayList<MenuItem> pesananPelanggan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_MENU = "menu.txt";
    private static final String FILE_STRUK = "struk_pesanan.txt";

    public static void main(String[] args) {
        // Load menu dari file saat program mulai 
        bacaMenuDariFile();

        boolean running = true;
        while (running) { // Struktur pengulangan [cite: 79]
            System.out.println("\n=== MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu Baru");
            System.out.println("2. Tampilkan Daftar Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Hitung Total & Cetak Struk");
            System.out.println("5. Simpan Menu & Keluar");
            System.out.print("Pilih menu: ");

            try { // Exception handling untuk input 
                int pilihan = scanner.nextInt();
                scanner.nextLine(); // Konsumsi newline

                switch (pilihan) { // Struktur keputusan [cite: 79]
                    case 1:
                        tambahMenu();
                        break;
                    case 2:
                        tampilkanDaftarMenu();
                        break;
                    case 3:
                        terimaPesanan();
                        break;
                    case 4:
                        hitungTotalDanCetak();
                        break;
                    case 5:
                        simpanMenuKeFile();
                        System.out.println("Terima kasih!");
                        running = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan angka yang valid!");
                scanner.nextLine(); // Bersihkan buffer
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    // Fitur 1: Tambah Menu (Makanan, Minuman, Diskon) [cite: 73]
    private static void tambahMenu() {
        System.out.println("\n--- Tambah Menu ---");
        System.out.println("1. Makanan\n2. Minuman\n3. Diskon");
        System.out.print("Pilih jenis: ");
        int jenis = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nama Item: ");
        String nama = scanner.nextLine();

        if (jenis == 1) {
            System.out.print("Harga: ");
            double harga = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Jenis Makanan (cth: Pedas/Goreng): ");
            String info = scanner.nextLine();
            daftarMenu.add(new Makanan(nama, harga, info));
        } else if (jenis == 2) {
            System.out.print("Harga: ");
            double harga = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Jenis Minuman (cth: Dingin/Panas): ");
            String info = scanner.nextLine();
            daftarMenu.add(new Minuman(nama, harga, info));
        } else if (jenis == 3) {
            System.out.print("Besar Potongan (Rp): ");
            double diskon = scanner.nextDouble();
            daftarMenu.add(new Diskon(nama, diskon));
        } else {
            System.out.println("Jenis tidak valid.");
        }
    }

    // Fitur 2: Tampilkan Menu [cite: 74]
    private static void tampilkanDaftarMenu() {
        System.out.println("\n--- Daftar Menu Restoran ---");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu kosong.");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                // Polymorphism: memanggil metode tampilMenu() sesuai tipe objek [cite: 93]
                daftarMenu.get(i).tampilMenu();
            }
        }
    }

    // Fitur 3: Terima Pesanan [cite: 75]
    private static void terimaPesanan() {
        tampilkanDaftarMenu();
        System.out.print("\nMasukkan nomor menu yang dipesan (0 untuk selesai): ");
        while (true) {
            try {
                int index = scanner.nextInt();
                if (index == 0) break;
                
                // Exception handling akses index 
                if (index > 0 && index <= daftarMenu.size()) {
                    MenuItem item = daftarMenu.get(index - 1);
                    pesananPelanggan.add(item);
                    System.out.println(item.getNama() + " ditambahkan ke pesanan.");
                } else {
                    throw new IndexOutOfBoundsException("Nomor menu tidak tersedia.");
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan angka!");
                scanner.nextLine();
            }
            System.out.print("Pilih menu lagi (0 keluar): ");
        }
    }

    // Fitur 4: Hitung Total & I/O File Struk [cite: 76, 78]
    private static void hitungTotalDanCetak() {
        if (pesananPelanggan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        double totalHarga = 0;
        double totalDiskon = 0;
        StringBuilder struk = new StringBuilder();

        struk.append("=== STRUK PESANAN ===\n");
        for (MenuItem item : pesananPelanggan) {
            if (item instanceof Makanan || item instanceof Minuman) {
                totalHarga += item.getHarga();
                struk.append(String.format("%-20s : Rp%.2f\n", item.getNama(), item.getHarga()));
            } else if (item instanceof Diskon) {
                // Logika khusus untuk Diskon [cite: 63]
                double potongan = ((Diskon) item).getBesarDiskon();
                totalDiskon += potongan;
                struk.append(String.format("%-20s : -Rp%.2f\n", item.getNama(), potongan));
            }
        }

        double grandTotal = totalHarga - totalDiskon;
        if (grandTotal < 0) grandTotal = 0;

        struk.append("---------------------\n");
        struk.append(String.format("Subtotal             : Rp%.2f\n", totalHarga));
        struk.append(String.format("Total Diskon         : Rp%.2f\n", totalDiskon));
        struk.append(String.format("TOTAL BAYAR          : Rp%.2f\n", grandTotal));

        System.out.println(struk.toString());

        // Menyimpan struk ke file 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_STRUK))) {
            writer.write(struk.toString());
            System.out.println("Struk berhasil disimpan ke " + FILE_STRUK);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
        
        // Reset pesanan setelah bayar
        pesananPelanggan.clear();
    }

    // Operasi File: Simpan Menu 
    private static void simpanMenuKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : daftarMenu) {
                String line = "";
                if (item instanceof Makanan) {
                    line = "MAKANAN," + item.getNama() + "," + item.getHarga() + "," + ((Makanan) item).getJenisMakanan();
                } else if (item instanceof Minuman) {
                    line = "MINUMAN," + item.getNama() + "," + item.getHarga() + "," + ((Minuman) item).getJenisMinuman();
                } else if (item instanceof Diskon) {
                    line = "DISKON," + item.getNama() + "," + ((Diskon) item).getBesarDiskon();
                }
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Data menu berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // Operasi File: Baca Menu 
    private static void bacaMenuDariFile() {
        File file = new File(FILE_MENU);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals("MAKANAN")) {
                    daftarMenu.add(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("MINUMAN")) {
                    daftarMenu.add(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("DISKON")) {
                    daftarMenu.add(new Diskon(parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}