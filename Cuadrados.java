import java.util.Scanner;

public class SecuenciaCuadrados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");
        int limite = scanner.nextInt();

        int i = 1;
        do {
            System.out.println(i + "^2 = " + (i * i));
            i++;
        } while (i <= limite);

        scanner.close();
    }
}