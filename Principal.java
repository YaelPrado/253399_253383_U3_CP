import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        ArbolParticipantes arbol = new ArbolParticipantes();
        Scanner entrada = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n===== CONCURSO: REGISTRO DE PARTICIPANTES =====");
            System.out.println("1. Agregar participante");
            System.out.println("2. Visualizar matrícula y categoría de los participantes");
            System.out.println("3. Visualizar estadísticas");
            System.out.println("4. Salir");
            opc = leerEntero(entrada, "Opción: ", 1, 4);

            switch (opc) {
                case 1:
                    agregarParticipante(arbol, entrada);
                    break;
                case 2:
                    if (arbol.estaVacio()) {
                        System.out.println("No hay participantes registrados.");
                    } else {
                        arbol.visualizarParticipantes();
                    }
                    break;
                case 3:
                    mostrarEstadisticas(arbol);
                    break;
                case 4:
                    System.out.println("Fin del programa.");
                    break;
            }
        } while (opc != 4);

        entrada.close();
    }

    private static void agregarParticipante(ArbolParticipantes arbol, Scanner entrada) {
        int matricula = leerEntero(entrada, "Matrícula: ", 1, Integer.MAX_VALUE);

        System.out.println("Categoría:");
        System.out.println("1. Principiante");
        System.out.println("2. Intermedio");
        System.out.println("3. Avanzado");
        int opcCategoria = leerEntero(entrada, "Seleccione la categoría: ", 1, 3);
        Categoria categoria = Categoria.values()[opcCategoria - 1];

        int edad = leerEntero(entrada, "Edad: ", 1, 120);

        if (arbol.agregar(new Participante(matricula, categoria, edad))) {
            System.out.println("Participante agregado correctamente.");
        } else {
            System.out.println("La matrícula " + matricula + " ya está registrada. No se agregó el participante.");
        }
    }

    private static void mostrarEstadisticas(ArbolParticipantes arbol) {
        if (arbol.estaVacio()) {
            System.out.println("No hay participantes registrados.");
            return;
        }

        System.out.printf("Promedio de edades: %.2f años%n", arbol.promedioEdades());

        System.out.println("Participantes por categoría:");
        int[] conteo = arbol.contarPorCategoria();
        Categoria[] categorias = Categoria.values();
        for (int i = 0; i < categorias.length; i++) {
            System.out.println("  " + categorias[i] + ": " + conteo[i]);
        }
    }

    private static int leerEntero(Scanner entrada, String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Dato no válido. Ingrese un número entre " + minimo + " y " + maximo + ".");
        }
    }
}
