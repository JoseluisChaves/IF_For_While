import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("=== Validador de contraseña ===");
    System.out.print("Ingrese la contraseña: ");
    String password = sc.nextLine();

    boolean tieneLongitudMinima = password.length() >= 8;
    boolean tieneMayuscula = false;
    boolean tieneDigito = false;
    boolean tieneEspecial = false;

    String caracteresEspeciales = "!@#$%^&*";

    int i = 0;
    while (i < password.length()) {
        char c = password.charAt(i);

        if (Character.isUpperCase(c)) {
            tieneMayuscula = true;
        }
        if (Character.isDigit(c)) {
            tieneDigito = true;
        }
        if (caracteresEspeciales.indexOf(c) != -1) {
            tieneEspecial = true;
        }

        i++;
    }

    System.out.println("\n--- Resultado de la validación ---");
    System.out.println((tieneLongitudMinima ? "[OK] " : "[X] ") + "Al menos 8 caracteres");
    System.out.println((tieneMayuscula ? "[OK] " : "[X] ") + "Al menos una letra mayúscula");
    System.out.println((tieneDigito ? "[OK] " : "[X] ") + "Al menos un dígito");
    System.out.println((tieneEspecial ? "[OK] " : "[X] ") + "Al menos un carácter especial (!@#$%^&*)");

    boolean esValida = tieneLongitudMinima && tieneMayuscula && tieneDigito && tieneEspecial;
    System.out.println("\nLa contraseña es " + (esValida ? "VÁLIDA." : "INVÁLIDA."));

    sc.close();
}