import java.util.Scanner;

public class SecuenciaAritmetica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        int actual = scanner.nextInt();

        System.out.print("Ingresa la diferencia: ");
        int diferencia = scanner.nextInt();

        System.out.print("Ingresa el número máximo: ");
        int maximo = scanner.nextInt();

        do {
            System.out.println(actual);
            actual += diferencia;
        } while (actual <= maximo);

        scanner.close();
    }
}