import java.util.InputMismatchException;
import java.util.Scanner;

public class KelulusanMahasiswa {

    private static final double BATAS_LULUS = 60.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine().trim();

            if (nama.isEmpty()) {
                System.out.println("Nama tidak boleh kosong.");
                return; 
            }

            System.out.print("Masukkan nilai ujian akhir (0.0 - 100.0): ");
            double nilai = input.nextDouble();

            if (nilai < 0.0 || nilai > 100.0) {
                System.out.println("Nilai harus dalam rentang 0.0 - 100.0.");
            } else {
                String status = tentukanStatus(nilai);

                System.out.printf("Nama: %s | Nilai: %.2f | Status: %s%n", nama, nilai, status);
            }

        } catch (InputMismatchException e) {
            System.out.println("Input nilai harus berupa angka (boleh desimal).");
        } finally {
            input.close();
        }
    }

    /**
     * Menentukan status kelulusan mahasiswa berdasarkan nilai.
     * @param nilai Nilai ujian akhir
     * @return "Lulus" jika nilai >= BATAS_LULUS, "Tidak Lulus" jika < BATAS_LULUS
     */
    public static String tentukanStatus(double nilai) {
        return (nilai >= BATAS_LULUS) ? "Lulus" : "Tidak Lulus";
    }
}
