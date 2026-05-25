import java.util.Scanner;

public class FindContact {
    public static void main(String[] args) {
        // Scanner dipakai buat membaca kata yang ingin dicari.
        Scanner scanner = new Scanner(System.in);

        // Data kontak dibuat dalam bentuk array 2 dimensi.
        // Urutan kolomnya adalah nomor HP, nama pemain, dan club.
        String[][] contacts = {
                {"08123123121", "Lionel Messi", "Barcelona"},
                {"08123123122", "Cristiano Ronaldo", "Real Madrid"},
                {"08123123123", "Ricardo Kaka", "AC Milan"},
                {"08123123124", "Karim Benzema", "Real Madrid"},
                {"08123123125", "David de Gea", "Manchester United"}
        };

        System.out.print("Masukkan nama/club yang ingin dicari : ");

        // Input dibuat huruf kecil supaya pencarian tidak membedakan huruf besar dan kecil.
        String keyword = scanner.nextLine().toLowerCase();

        // Variabel ini buat mengecek apakah ada data yang ketemu atau tidak.
        boolean ketemu = false;

        // Perulangan ini mengecek data kontak dari baris pertama sampai terakhir.
        for (int i = 0; i < contacts.length; i++) {
            // Setiap kolom disimpan ke variabel supaya lebih mudah dipakai.
            String nomor = contacts[i][0];
            String nama = contacts[i][1];
            String club = contacts[i][2];

            // Nama dan club juga dibuat huruf kecil supaya cocok dengan keyword.
            String namaKecil = nama.toLowerCase();
            String clubKecil = club.toLowerCase();

            // Jika keyword ada di nama atau club, maka data kontak ditampilkan.
            if (namaKecil.contains(keyword) || clubKecil.contains(keyword)) {
                System.out.println(nomor + " - " + nama + " / " + club);

                // Jika masuk ke kondisi ini berarti minimal ada satu data yang ketemu.
                ketemu = true;
            }
        }

        // Kalau sampai akhir tidak ada yang ketemu, tampilkan pesan gagal.
        if (!ketemu) {
            System.out.println("Maaf, nama yang Anda cari tidak ditemukan.");
        }

        // Scanner ditutup setelah program selesai.
        scanner.close();
    }
}
