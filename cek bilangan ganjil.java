import java.util.Scanner;

public class OddEvenChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int num = scanner.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " adalah bilangan genap.");
        } else {
            System.out.println(num + " adalah bilangan ganjil.");
        }
    }
}