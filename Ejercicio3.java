import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);

    double saldo = 500000;
    int retirosRealizados = 0;
    final int LIMITE_RETIROS_DIARIOS = 3;
    boolean salir = false;

    System.out.println("=== Cajero automático ===");

    while (!salir) {
        System.out.println("\n----- MENÚ -----");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Retirar dinero");
        System.out.println("3. Consignar dinero");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");

        int opcion = sc.nextInt();

        if (opcion == 1) {
            System.out.println("Su saldo actual es: $" + saldo);

        } else if (opcion == 2) {
            if (retirosRealizados >= LIMITE_RETIROS_DIARIOS) {
                System.out.println("Ha alcanzado el límite de " + LIMITE_RETIROS_DIARIOS + " retiros diarios.");
            } else {
                System.out.print("Ingrese el monto a retirar: ");
                double monto = sc.nextDouble();

                if (monto <= 0) {
                    System.out.println("El monto debe ser mayor a cero.");
                } else if (monto > saldo) {
                    System.out.println("Fondos insuficientes. Su saldo es: $" + saldo);
                } else {
                    saldo -= monto;
                    retirosRealizados++;
                    System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
                    System.out.println("Retiros realizados hoy: " + retirosRealizados + "/" + LIMITE_RETIROS_DIARIOS);
                }
            }

        } else if (opcion == 3) {
            System.out.print("Ingrese el monto a consignar: ");
            double monto = sc.nextDouble();

            if (monto <= 0) {
                System.out.println("El monto debe ser mayor a cero.");
            } else {
                saldo += monto;
                System.out.println("Consignación exitosa. Nuevo saldo: $" + saldo);
            }

        } else if (opcion == 4) {
            salir = true;
            System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");

        } else {
            System.out.println("Opción inválida, intente de nuevo.");
        }
    }

    sc.close();
}