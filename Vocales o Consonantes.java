import java.util.Scanner;

public class VocalesOConsonantes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Ingresa una letra (o un espacio para salir): ");
            String entrada = scanner.nextLine();

            if (entrada.equals(" ")) {
                break;
            }

            if (entrada.length() > 0) {
                char letra = Character.toLowerCase(entrada.charAt(0));
                if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                    System.out.println("Es una vocal.");
                } else if (Character.isLetter(letra)) {
                    System.out.println("Es una consonante.");
                } else {
                    System.out.println("No es una letra válida.");
                }
            }
        }

        scanner.close();
    }
}