import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Masukkan usia Anda: ");
            int usia = scanner.nextInt();

            periksaUsia(usia);
            System.out.println("Usia valid: " + usia + " tahun");

        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Input tidak valid. Harap masukkan angka.");
        } finally {
            scanner.close();
        }
    }

    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    public static void periksaUsia(int usia) throws InvalidAgeException {
        if (usia <= 0) {
            throw new InvalidAgeException("Usia harus lebih besar dari 0.");
        } else if (usia >= 120) {
            throw new InvalidAgeException("Usia harus kurang dari 120.");
        }
    }
}
