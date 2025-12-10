import java.util.Scanner;

class ModelTransaksi {
    private String namaMenu;
    private int harga;
    private int jumlah;

    public void setNamaMenu(String namaMenu){
        this.namaMenu = namaMenu;
    }
    public String getNamaMenu(){
        return namaMenu;
    }

    public void setHarga(int harga){
        this.harga = harga;
    }
    public int getHarga(){
        return harga;
    }

    public void setJumlah(int jumlah){
        this.jumlah = jumlah;
    }
    public int getJumlah(){
        return jumlah;
    }
}

public class JurnalMandiri {

    Scanner sc = new Scanner(System.in);
    ModelTransaksi[] transaksi = new ModelTransaksi[100];
    int index = 0;

    public static void main(String[] args) {
        JurnalMandiri app = new JurnalMandiri();
        app.runThis();
    }

    void runThis(){
        int pilih = 0;
        while (pilih != 3) {
            pilih = menuApps();

            switch (pilih) {
                case 1:
                    inputTransaksi();
                    break;
                case 2:
                    viewTransaksi();
                    break;
                case 3:
                    System.out.println("Aplikasi berhenti...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    public int menuApps(){
        System.out.println("\n=== MENU APPS ===");
        System.out.println("1. Add transaksi");
        System.out.println("2. Show transaksi");
        System.out.println("3. Stop apps");
        System.out.print("Masukkan angka 1-3 : ");

        return sc.nextInt();
    }

    public void inputTransaksi(){
        System.out.println("\n=== PILIH MENU MAKANAN ===");
        System.out.println("1. Ayam Goreng  - Rp 6000");
        System.out.println("2. Bebek goreng  - Rp 10000");
        System.out.println("3. Minuman kesehatan Air Mata Buaya   - Rp 8000");
        System.out.print("Pilih menu (1-3): ");

        int pilih = sc.nextInt();

        String nama = "";
        int harga = 0;

        switch (pilih) {
            case 1:
                nama = "Ayam Goreng";
                harga = 6000;
                break;
            case 2:
                nama = "Bebek goreng";
                harga = 10000;
                break;
            case 3:
                nama = "Minuman kesehatan Air Mata Buaya";
                harga = 8000;
                break;
            default:
                System.out.println("Menu tidak valid!");
                return;
        }

        System.out.print("Masukan jumlah: ");
        int jumlah = sc.nextInt();

        ModelTransaksi m = new ModelTransaksi();
        m.setNamaMenu(nama);
        m.setHarga(harga);
        m.setJumlah(jumlah);

        transaksi[index] = m;
        index++;

        System.out.println("Transaksi berhasil ditambahkan!");
    }

    public void viewTransaksi(){
        System.out.println("\n=== DAFTAR TRANSAKSI ===");

        if (index == 0) {
            System.out.println("Belum ada transaksi!");
            return;
        }

        for (int i = 0; i < index; i++) {
            System.out.println("\nTransaksi ke-" + (i + 1));
            System.out.println("Nama menu : " + transaksi[i].getNamaMenu());
            System.out.println("Harga     : " + transaksi[i].getHarga());
            System.out.println("Jumlah    : " + transaksi[i].getJumlah());
        }
    }
}
