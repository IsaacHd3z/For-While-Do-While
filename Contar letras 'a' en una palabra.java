import java.util.Scanner;

public class ContarLetraA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine();

        int contador = 0;
        for (int i = 0; i < palabra.length(); i++) {
            char c = Character.toLowerCase(palabra.charAt(i));
            if (c == 'a') {
                contador++;
            }
        }

        System.out.println("La letra 'a' aparece " + contador + " veces.");
        scanner.close();
    }
}