import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;

        // baca jumlah angka (validasi)
        while (true) {
            System.out.print("Masukkan jumlah angka: ");
            String line = sc.nextLine().trim();
            try {
                n = Integer.parseInt(line);
                if (n <= 0) {
                    System.out.println("Jumlah harus > 0.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Masukkan bilangan bulat untuk jumlah.");
            }
        }

        long[] angka = new long[n];

        // minta satu baris berisi tepat n angka
        while (true) {
            System.out.printf("Masukkan %d angka (pisahkan spasi):%n", n);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Input kosong, coba lagi.");
                continue;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != n) {
                System.out.printf("Anda memasukkan %d angka, tetapi diminta %d. Coba lagi.%n", parts.length, n);
                continue;
            }

            boolean ok = true;
            for (int i = 0; i < n; i++) {
                try {
                    angka[i] = Long.parseLong(parts[i]);
                } catch (NumberFormatException ex) {
                    System.out.println("Semua input harus bilangan bulat. Ulangi baris input.");
                    ok = false;
                    break;
                }
            }
            if (ok) break;
        }

        long total = 0;
        for (long v : angka) total += v;
        double rata = (double) total / n;
        System.out.println("Rata-rata: " + rata);

        sc.close();
    }
}
