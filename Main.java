import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner n = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();

        int opcion = 0;
        int numero = 0;
        String textoOpcion;
        String textoNumero;
        String descripcion;

        while (opcion != 4) {
            mostrarMenu();

            System.out.print("Selecciona una opción: ");
            textoOpcion = n.nextLine();

            try {
                opcion = Integer.parseInt(textoOpcion);
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la nueva tarea: ");
                    descripcion = n.nextLine();

                    if (descripcion.isEmpty()) {
                        System.out.println("\nLa tarea no puede estar vacía.");
                    } else {
                        gestor.agregarTarea(descripcion);
                    }
                    break;

                case 2:
                    gestor.mostrarTareas();
                    break;

                case 3:
                    System.out.print("Número de tarea a completar: ");
                    textoNumero = n.nextLine();

                    try {
                        numero = Integer.parseInt(textoNumero);
                        gestor.completarTarea(numero);
                    } catch (NumberFormatException e) {
                        System.out.println("\nDebes ingresar un número.");
                    }
                    break;

                case 4:
                    System.out.println("\nPrograma finalizado.");
                    break;

                default:
                    System.out.println("\nOpción inválida.");
                    break;
            }

            System.out.println();
        }

        n.close();
    }

    public static void mostrarMenu() {
        System.out.println("GESTOR DE TAREAS");
        System.out.println(" ");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas");
        System.out.println("3. Completar tarea");
        System.out.println("4. Salir");
    }
}