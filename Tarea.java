public class Tarea {

    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion, boolean completada) {
        this.descripcion = descripcion;
        this.completada = completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public void completar() {
        completada = true;
    }

    public String convertirATexto() {
        if (completada) {
            return "1;" + descripcion;
        }

        return "0;" + descripcion;
    }
}