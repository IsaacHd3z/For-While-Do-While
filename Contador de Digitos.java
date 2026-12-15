import java.util.Scanner;

public class ContadorDigitos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero: ");
        int numero = scanner.nextInt();

        int temp = Math.abs(numero);
        int digitos = 0;

        if (temp == 0) {
            digitos = 1;
        } else {
            while (temp > 0) {
                temp /= 10;
                digitos++;
            }
        }

        System.out.println("El número tiene " + digitos + " dígito(s).");
        scanner.close();
    }
}