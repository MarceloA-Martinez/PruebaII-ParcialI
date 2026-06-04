import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorTareas {

    private File archivo;

    public GestorTareas() {
        archivo = new File("tareas.txt");

        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("No se pudo crear el archivo.");
        }
    }

    public void agregarTarea(String descripcion) {
        try {
            FileWriter escritor = new FileWriter(archivo, true);
            escritor.write("0;" + descripcion + "\n");
            escritor.close();

            System.out.println("\n✓ Tarea agregada: " + descripcion);
        } catch (IOException e) {
            System.out.println("No se pudo guardar la tarea.");
        }
    }

    public void mostrarTareas() {
        ArrayList<Tarea> tareas = leerTareas();

        System.out.println("\nLISTA DE TAREAS");
        System.out.println("====================");

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas guardadas.");
            return;
        }

        for (int i = 0; i < tareas.size(); i++) {
            Tarea tarea = tareas.get(i);

            if (tarea.estaCompletada()) {
                System.out.println((i + 1) + ". [✓] " + tarea.getDescripcion());
            } else {
                System.out.println((i + 1) + ". [ ] " + tarea.getDescripcion());
            }
        }
    }

    public void completarTarea(int numero) {
        ArrayList<Tarea> tareas = leerTareas();

        if (numero < 1 || numero > tareas.size()) {
            System.out.println("\nNúmero de tarea inválido.");
            return;
        }

        Tarea tareaSeleccionada = tareas.get(numero - 1);

        if (tareaSeleccionada.estaCompletada()) {
            System.out.println("\nLa tarea ya estaba completada.");
            return;
        }

        tareaSeleccionada.completar();
        guardarTodasLasTareas(tareas);

        System.out.println("\n✓ Tarea #" + numero + " completada: "
                + tareaSeleccionada.getDescripcion());
    }

    private ArrayList<Tarea> leerTareas() {
        ArrayList<Tarea> tareas = new ArrayList<>();

        try {
            FileReader lector = new FileReader(archivo);

            String linea = "";
            int caracter;

            while ((caracter = lector.read()) != -1) {
                if (caracter == '\n') {
                    agregarLineaALista(linea, tareas);
                    linea = "";
                } else if (caracter != '\r') {
                    linea += (char) caracter;
                }
            }

            if (!linea.isEmpty()) {
                agregarLineaALista(linea, tareas);
            }

            lector.close();
        } catch (IOException e) {
            System.out.println("No se pudieron leer las tareas.");
        }

        return tareas;
    }

    private void agregarLineaALista(String linea, ArrayList<Tarea> tareas) {
        if (linea.length() < 3) {
            return;
        }

        boolean completada = linea.charAt(0) == '1';
        String descripcion = linea.substring(2);

        tareas.add(new Tarea(descripcion, completada));
    }

    private void guardarTodasLasTareas(ArrayList<Tarea> tareas) {
        try {
            FileWriter escritor = new FileWriter(archivo);

            for (Tarea tarea : tareas) {
                escritor.write(tarea.convertirATexto() + "\n");
            }

            escritor.close();
        } catch (IOException e) {
            System.out.println("No se pudieron guardar los cambios.");
        }
    }
}