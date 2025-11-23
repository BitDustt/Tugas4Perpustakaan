import java.util.Scanner;

class Buku {
    String isbn;
    String judul;

    Buku(String isbn, String judul) {
        this.isbn = isbn;
        this.judul = judul;
    }
}

class Mahasiswa {
    String nim;
    String nama;
    Buku[] daftarBuku;       
    int jumlahPinjam = 0;    

    Mahasiswa(String nim, String nama, int kapasitas) {
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new Buku[kapasitas];
    }

    void pinjam(Buku buku) {
        if (jumlahPinjam < daftarBuku.length) {
            daftarBuku[jumlahPinjam] = buku;
            jumlahPinjam++;
        } else {
            System.out.println("Kapasitas buku yang dipinjam sudah penuh!");
        }
    }

    void cetakData() {
        System.out.println("=======================================================");
        System.out.println("");
        System.out.println("Nim   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("");
        System.out.println("-------------------------------------------------------");
        System.out.printf("| %-3s | %-15s | %-27s |\n", "No", "Isbn", "Judul");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < jumlahPinjam; i++) {
            System.out.printf("| %-3d | %-15s | %-27s |\n",
                    (i + 1),
                    daftarBuku[i].isbn,
                    daftarBuku[i].judul);
        }

        System.out.println("-------------------------------------------------------");
    }
}

public class Tugas4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM Mahasiswa : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama Mahasiswa : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama, 10);

        System.out.print("Berapa buku yang ingin dipinjam? : ");
        int jumlah = input.nextInt();
        input.nextLine(); 

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nBuku ke-" + (i + 1));

            System.out.print("Masukkan ISBN  : ");
            String isbn = input.nextLine();

            System.out.print("Masukkan Judul : ");
            String judul = input.nextLine();

            Buku b = new Buku(isbn, judul);

            mhs.pinjam(b);
        }

        mhs.cetakData();
    }
}
