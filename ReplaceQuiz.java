import java.util.Scanner;

public class ReplaceQuiz {
    public static void main(String[] args) {
        // Scanner dipakai buat membaca huruf yang ditebak user.
        Scanner scanner = new Scanner(System.in);

        // Ini kalimat jawaban yang harus ditebak.
        String answer = "Makan nasi";

        // Array ini berisi tampilan sementara, awalnya huruf masih diganti underscore.
        char[] tampilan = new char[answer.length()];

        // Bagian ini membuat tampilan awal, huruf jadi '_' dan spasi tetap spasi.
        for (int i = 0; i < answer.length(); i++) {
            if (answer.charAt(i) == ' ') {
                tampilan[i] = ' ';
            } else {
                tampilan[i] = '_';
            }
        }

        // Program akan terus berjalan selama tampilan belum sama dengan jawaban asli.
        while (!String.valueOf(tampilan).equals(answer)) {
            // Tampilan sementara dicetak supaya user tahu huruf yang sudah benar.
            System.out.println(String.valueOf(tampilan));
            System.out.print("Masukkan huruf : ");

            // Input dibaca sebagai String supaya bisa dicek kalau user tidak mengetik apa-apa.
            String input = scanner.nextLine();

            // Kalau input kosong, program langsung lanjut meminta huruf lagi.
            if (input.length() == 0) {
                continue;
            }

            // Huruf yang dipakai hanya karakter pertama dari input user.
            char huruf = Character.toLowerCase(input.charAt(0));

            // Perulangan ini mengecek huruf tebakan ke semua huruf dalam jawaban.
            for (int i = 0; i < answer.length(); i++) {
                // Huruf jawaban dibuat kecil supaya input besar/kecil tetap dianggap sama.
                char hurufJawaban = Character.toLowerCase(answer.charAt(i));

                // Kalau hurufnya cocok, maka posisi tersebut dibuka.
                if (hurufJawaban == huruf) {
                    tampilan[i] = answer.charAt(i);
                }
            }
        }

        // Kalau while selesai, berarti semua huruf sudah berhasil ditebak.
        System.out.println("Jawabannya : " + answer);
        System.out.println("Anda berhasil!");

        // Scanner ditutup karena program sudah selesai.
        scanner.close();
    }
}
