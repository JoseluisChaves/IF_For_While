import java.util.Scanner;

void main() {

    Scanner sc = new Scanner(System.in);

    System.out.println("=== Pirámide numérica ===");
    System.out.print("Ingrese la altura de la pirámide (n): ");
    int n = sc.nextInt();

    System.out.print("¿Desea centrar la pirámide? (S/N): ");
    String respuesta = sc.next();
    boolean centrar = respuesta.equalsIgnoreCase("S");

    int anchoMaximo = calcularAnchoFila(n, n);

    System.out.println("\n--- Pirámide normal ---");
    int fila = 1;
    while (fila <= n) {
        if (centrar) {
            int anchoFilaActual = calcularAnchoFila(fila, n);
            imprimirEspacios((anchoMaximo - anchoFilaActual) / 2);
        }
        imprimirFila(1, fila);
        fila++;
    }

    System.out.println("\n--- Pirámide invertida ---");
    fila = n;
    while (fila >= 1) {
        if (centrar) {
            int anchoFilaActual = calcularAnchoFila(fila, n);
            imprimirEspacios((anchoMaximo - anchoFilaActual) / 2);
        }
        imprimirFila(1, fila);
        fila--;
    }

    sc.close();
}

private static void imprimirFila(int desde, int hasta) {
    int contador = desde;
    StringBuilder linea = new StringBuilder();
    while (contador <= hasta) {
        linea.append(contador);
        if (contador < hasta) {
            linea.append(" ");
        }
        contador++;
    }
    System.out.println(linea);
}

private static int calcularAnchoFila(int cantidad, int nMax) {
    int ancho = 0;
    int contador = 1;
    while (contador <= cantidad) {
        ancho += String.valueOf(contador).length();
        if (contador < cantidad) {
            ancho += 1;
        }
        contador++;
    }
    return ancho;
}

private static void imprimirEspacios(int cantidad) {
    int contador = 0;
    while (contador < cantidad) {
        System.out.print(" ");
        contador++;
    }
}