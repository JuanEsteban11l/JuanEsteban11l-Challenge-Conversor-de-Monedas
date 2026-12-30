import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Conversor conversor = new Conversor();

        while (true) {
            System.out.println("**********************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar => Peso argentino");
            System.out.println("2) Peso argentino => Dólar");
            System.out.println("3) Dólar => Real brasileño");
            System.out.println("4) Real brasileño => Dólar");
            System.out.println("5) Dólar => Peso colombiano");
            System.out.println("6) Peso colombiano => Dólar");
            System.out.println("7) Salir");
            System.out.println("Elija una opción válida: ");
            System.out.println("**********************");

            String opcion = scanner.nextLine().trim();

            if (opcion.equals("7")) {
                System.out.println("Gracias por usar el conversor de monedas");
                break;
            }

            if (!opcion.matches("[1-6]")) {
                System.out.println("Opción no válida, inténtelo de nuevo.");
                continue;
            }

            System.out.print("Ingrese el valor que desea convertir: ");
            try {
                double monto = leerMonto(scanner.nextLine());
                System.out.println(conversor.convertir(Integer.parseInt(opcion), monto));
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número. Ejemplo válido: 150.50");
            }
        }

        scanner.close();
    }

    // Acepta tanto 10.5 como 10,5.
    static double leerMonto(String texto) {
        return Double.parseDouble(texto.trim().replace(',', '.'));
    }
}
