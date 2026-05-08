import java.util.Scanner;

// ===========
// CLASS MENU
// ===========
class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

// ===========
// CLASS UTAMA
// ===========

public class Main {

    static void tampilkanMakanan(Menu[] makanan) {
        System.out.println("====MENU MAKANAN====");
        System.out.println("1. " + makanan[0].nama + " - Rp" + makanan[0].harga);
        System.out.println("2. " + makanan[1].nama + " - Rp" + makanan[1].harga);
        System.out.println("3. " + makanan[2].nama + " - Rp" + makanan[2].harga);
        System.out.println("4. " + makanan[3].nama + " - Rp" + makanan[3].harga);
    }

    static void tampilkanMinuman(Menu[] minuman) {
        System.out.println("====MENU MINUMAN====");
        System.out.println("1. " + minuman[0].nama + " - Rp" + minuman[0].harga);
        System.out.println("2. " + minuman[1].nama + " - Rp" + minuman[1].harga);
        System.out.println("3. " + minuman[2].nama + " - Rp" + minuman[2].harga);
        System.out.println("4. " + minuman[3].nama + " - Rp" + minuman[3].harga);
    }

    // Tambahkan Kategori Pesanan
    static void inputPesanan(Scanner input, Menu[] menu,
        String[] pesanan, int[] jumlah, double[] harga,
        String[] kategoriPesanan, int index) {

        System.out.println("Pilih menu (1-4): ");
        int pilih = input.nextInt();

        System.out.println("Jumlah: ");
        jumlah[index] = input.nextInt();

        pesanan[index] = menu[pilih - 1].nama;
        harga[index] = menu[pilih - 1].harga * jumlah[index];

        // Memakai Kategori
        kategoriPesanan[index] = menu[pilih - 1].kategori;
    }

    static double hitungDiskon(double total) {
        if (total > 100000) {
            return total * 0.1;
        }
        return 0;
    }

    static double hitungPromoMinuman(double total, double totalMinuman) {
        if (total > 50000) {
            return totalMinuman * 0.5;
        }
        return 0;
    }

    // Menampilkan Kategori Pada Struk
    static void cetakStruk(String[] pesanan, int[] jumlah, double[] harga,
        String[] kategoriPesanan,
        double total, double totalMakanan,
        double diskon, double promo,
        double pajak, double service, double totalAkhir) {

        System.out.println("//=====Struk Pemesanan========");

        System.out.println(pesanan[0] + " (" + kategoriPesanan[0] + ") x" + jumlah[0] + " = Rp" + harga[0]);
        System.out.println(pesanan[1] + " (" + kategoriPesanan[1] + ") x" + jumlah[1] + " = Rp" + harga[1]);
        System.out.println(pesanan[2] + " (" + kategoriPesanan[2] + ") x" + jumlah[2] + " = Rp" + harga[2]);
        System.out.println(pesanan[3] + " (" + kategoriPesanan[3] + ") x" + jumlah[3] + " = Rp" + harga[3]);

        if (total > 100000) {
            System.out.println("Diskon 10% (karena > 100000) : -Rp" + diskon);
        }

        if (total > 50000) {
            System.out.println("Promo Minuman B1G1 : -Rp" + promo);
        }

        System.out.println("Pajak 10% : Rp" + pajak);
        System.out.println("Service : Rp" + service);

        System.out.println("================");
        System.out.println("Total Bayar : Rp" + totalAkhir);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Menu[] makanan = {
            new Menu("Lumpia", 10000, "Makanan"),
            new Menu("Lotek", 10000, "Makanan"),
            new Menu("Nasi Kuning", 7000, "Makanan"),
            new Menu("Nasi Bakar", 5000, "Makanan")
        };

        Menu[] minuman = {
            new Menu("Es Cincau", 10000, "Minuman"),
            new Menu("Es Gobak", 10000, "Minuman"),
            new Menu("Teh Hijau", 7000, "Minuman"),
            new Menu("Teh Manis", 5000, "Minuman")
        };

        tampilkanMakanan(makanan);
        tampilkanMinuman(minuman);

        String[] pesanan = new String[4];
        int[] jumlah = new int[4];
        double[] harga = new double[4];
        String[] kategoriPesanan = new String[4];

        double total = 0;
        double totalMakanan = 0;
        double totalMinuman = 0;

        System.out.println("\nMasukkan pesanan (Maks 4)");

        // Pesanan 1
        System.out.println("Kategori (1=Makanan, 2=Minuman): ");
        int k1 = input.nextInt();

        if (k1 == 1) {
            inputPesanan(input, makanan, pesanan, jumlah, harga, kategoriPesanan, 0);
            totalMakanan += harga[0];
        } else {
            inputPesanan(input, minuman, pesanan, jumlah, harga, kategoriPesanan, 0);
            totalMinuman += harga[0];
        }

        total += harga[0];

        // Pesanan 2
        System.out.println("Kategori (1=Makanan, 2=Minuman): ");
        int k2 = input.nextInt();

        if (k2 == 1) {
            inputPesanan(input, makanan, pesanan, jumlah, harga, kategoriPesanan, 1);
            totalMakanan += harga[1];
        } else {
            inputPesanan(input, minuman, pesanan, jumlah, harga, kategoriPesanan, 1);
            totalMinuman += harga[1];
        }

        total += harga[1];

        // Pesanan 3
        System.out.println("Kategori (1=Makanan, 2=Minuman): ");
        int k3 = input.nextInt();

        if (k3 == 1) {
            inputPesanan(input, makanan, pesanan, jumlah, harga, kategoriPesanan, 2);
            totalMakanan += harga[2];
        } else {
            inputPesanan(input, minuman, pesanan, jumlah, harga, kategoriPesanan, 2);
            totalMinuman += harga[2];
        }

        total += harga[2];

        // Pesanan 4
        System.out.println("Kategori (1=Makanan, 2=Minuman): ");
        int k4 = input.nextInt();

        if (k4 == 1) {
            inputPesanan(input, makanan, pesanan, jumlah, harga, kategoriPesanan, 3);
            totalMakanan += harga[3];
        } else {
            inputPesanan(input, minuman, pesanan, jumlah, harga, kategoriPesanan, 3);
            totalMinuman += harga[3];
        }

        total += harga[3];

        System.out.println("\n----Informasi Mengenai Promo ---");
        System.out.println("Diskon 10% jika totalnya > 100000");
        System.out.println("Promo minuman B1G1 apabila total belanja > 50000");

        double diskon = hitungDiskon(total);
        double promo = hitungPromoMinuman(total, totalMinuman);

        double pajak = (total - diskon - promo) * 0.1;
        double service = 20000;

        double totalAkhir = total - diskon - promo + pajak + service;

        cetakStruk(
            pesanan,
            jumlah,
            harga,
            kategoriPesanan,
            total,
            totalMakanan,
            diskon,
            promo,
            pajak,
            service,
            totalAkhir
        );

        input.close();
    }
}