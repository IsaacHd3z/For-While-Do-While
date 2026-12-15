import java.util.Scanner;

public class MediaPositivos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double suma = 0;
        int contador = 0;

        while (true) {
            System.out.print("Ingresa un número positivo (o uno negativo para terminar): ");
            double numero = scanner.nextDouble();

            if (numero < 0) {
                break;
            }

            suma += numero;
            contador++;
        }

        if (contador > 0) {
            double media = suma / contador;
            System.out.println("La media de los números positivos es: " + media);
        } else {
            System.out.println("No se ingresaron números positivos.");
        }

        scanner.close();
    }
}