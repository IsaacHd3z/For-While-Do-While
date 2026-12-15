import java.util.Scanner;

public class ConteoNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos números deseas ingresar?: ");
        int cantidad = scanner.nextInt();

        int mayores = 0;
        int menores = 0;
        int iguales = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingresa el número " + i + ": ");
            double num = scanner.nextDouble();

            if (num > 0) {
                mayores++;
            } else if (num < 0) {
                menores++;
            } else {
                iguales++;
            }
        }

        System.out.println("Mayores que 0: " + mayores);
        System.out.println("Menores que 0: " + menores);
        System.out.println("Iguales a 0: " + iguales);
        scanner.close();
    }
}