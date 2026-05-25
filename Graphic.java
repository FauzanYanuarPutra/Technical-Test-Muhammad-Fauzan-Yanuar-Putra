import java.util.Scanner;

public class Graphic {
    public static void main(String[] args) {
        // Scanner dipakai buat ambil input angka dari user.
        Scanner scanner = new Scanner(System.in);

        // Array ini buat menyimpan 5 data angka sesuai soal.
        int[] data = new int[5];

        // Variabel total nanti dipakai buat menghitung persentase.
        int total = 0;

        System.out.print("Masukkan data : ");

        // Input angka dimasukkan satu per satu ke dalam array.
        for (int i = 0; i < data.length; i++) {
            data[i] = scanner.nextInt();
        }

        // Semua isi array dijumlahkan dulu supaya dapat nilai totalnya.
        for (int i = 0; i < data.length; i++) {
            total = total + data[i];
        }

        System.out.println();

        // Setelah total dapat, setiap data dihitung persentasenya lalu dicetak.
        for (int i = 0; i < data.length; i++) {
            // Persentase awal dibuat 0 untuk jaga-jaga kalau totalnya 0.
            int persen = 0;

            // Rumus persentase adalah data dibagi total lalu dikali 100.
            if (total > 0) {
                persen = data[i] * 100 / total;
            }

            // Banyak bintang dibuat sama dengan nilai persentasenya.
            System.out.print(data[i] + " : " + persen + "% ");
            printStars(persen);
        }

        // Scanner ditutup karena sudah tidak dipakai lagi.
        scanner.close();
    }

    private static void printStars(int jumlah) {
        // Perulangan ini mencetak bintang sebanyak nilai jumlah.
        for (int i = 0; i < jumlah; i++) {
            System.out.print("*");
        }

        // Setelah selesai mencetak bintang, pindah ke baris baru.
        System.out.println();
    }
}
