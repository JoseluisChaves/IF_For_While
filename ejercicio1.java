import java.util.Scanner;
void main() {
    Scanner scaner = new Scanner(System.in); {

        System.out.println("=== Clasificador de triángulos ===");
        System.out.print("Ingrese el lado A: ");
        double a = scaner.nextDouble();
        System.out.print("Ingrese el lado B: ");
        double b = scaner.nextDouble();
        System.out.print("Ingrese el lado C: ");
        double c = scaner.nextDouble();

        boolean esValido = (a + b > c) && (a + c > b) && (b + c > a);

        if (!esValido) {
            System.out.println("Error: los valores ingresados no pueden formar un triángulo.");
        } else {
            if (a == b && b == c) {
                System.out.println("El triángulo es EQUILÁTERO.");
            }
            else if (a == b || b == c || a == c) {
                System.out.println("El triángulo es ISÓSCELES.");
            }
            else {
                System.out.println("El triángulo es ESCALENO.");
            }
        }

        scaner.close();
    }
}