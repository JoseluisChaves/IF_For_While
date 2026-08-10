import java.util.Scanner;
import java.util.Random;

void main() {
    Scanner sc = new Scanner(System.in);
    Random random = new Random(); {
        int numeroSecreto = random.nextInt(100) + 1; // entre 1 y 100
        int intentosMaximos = 7;
        int intentosUsados = 0;
        boolean adivino = false;

        System.out.println("=== Juego de adivinanza ===");
        System.out.println("Adivina el número entre 1 y 100. Tienes " + intentosMaximos + " intentos.");

        while (intentosUsados < intentosMaximos && !adivino) {
            System.out.print("\nIntento " + (intentosUsados + 1) + " de " + intentosMaximos + ". Ingresa tu número: ");
            int intento = sc.nextInt();
            intentosUsados++;

            int diferencia = Math.abs(numeroSecreto - intento);

            if (intento == numeroSecreto) {
                adivino = true;
                System.out.println("¡Felicidades! Adivinaste el número en " + intentosUsados + " intento(s).");
            } else if (intento > numeroSecreto) {
                System.out.println("Muy alto.");
                if (diferencia <= 10) {
                    System.out.println("Pista: estás muy caliente.");
                } else {
                    System.out.println("Pista: estás muy frío.");
                }
            } else {
                System.out.println("Muy bajo.");
                if (diferencia <= 10) {
                    System.out.println("Pista: estás muy caliente.");
                } else {
                    System.out.println("Pista: estás muy frío.");
                }
            }
        }

        if (!adivino) {
            System.out.println("\nSe acabaron tus intentos. El número era: " + numeroSecreto);
        }

        sc.close();

    }


}