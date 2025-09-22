import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception
class InvalidNumberException extends Exception {
    public InvalidNumberException(String message) {
        super(message);
    }
}

public class ValidatePositiveNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;

        while (true) {
            try {
                System.out.print("Masukkan angka positif: ");
                number = scanner.nextInt();

                if (number <= 0) {
                    throw new InvalidNumberException("Error: Angka harus lebih besar dari 0.");
                }

                System.out.println("Angka valid: " + number);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka bulat positif (contoh: 7).");
                scanner.nextLine(); 
            } catch (InvalidNumberException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}
