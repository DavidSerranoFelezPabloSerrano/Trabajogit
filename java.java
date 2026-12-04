// Importa la clase ArrayList para poder crear listas dinámicas
import java.util.ArrayList;

// Clase principal encargada de gestionar una lista de tareas
public class GestorTareas {

    // Lista privada que almacena las tareas como cadenas de texto
    private ArrayList<String> tareas = new ArrayList<>();

    // METODO 1: Agrega una nueva tarea a la lista y muestra un mensaje de confirmación
    public void agregarTarea(String tarea) {
        // Añade el texto de la tarea al final de la lista
        tareas.add(tarea);

        // Imprime en consola la confirmación con el nombre de la tarea
        System.out.println("Tarea añadida: " + tarea);
    }


    // METODO 2 Comprueba si la lista de tareas está vacia o rellena, e imprime su contenido en pantalla
    public void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println(i + " - " + tareas.get(i));
            }
        }
    }


    // METODO 3: Comprueba si una tarea específica ya existe dentro de la lista
    public boolean buscarTarea(String tarea) {
        // Devuelve 'true' si la lista contiene la tarea exacta, o 'false' si no está
        return tareas.contains(tarea);
    }


    // METODO 4 
    // Declara un Booleano
    public boolean estaVacia() {
    //  Llama al método isEmpty y devuelve true, si esta vacia, or false si tiene contenido
    return tareas.isEmpty();
    }


    // METODO 5: Elimina una tarea de la lista según su número de posición (índice)
    public void eliminarTarea(int posicion) {
        // Verifica que la posición esté dentro de los límites válidos de la lista
        if (posicion >= 0 && posicion < tareas.size()) {
            // Elimina la tarea ubicada en esa posición
            tareas.remove(posicion);
            // Muestra un mensaje confirmando la eliminación
            System.out.println("Tarea eliminada.");
        } else {
            // Muestra un aviso si el número está fuera de rango (negativo o mayor al total)
            System.out.println("Posición no válida.");
        }
    }


    // METODO 6
    // Devuelve la cantidad total de elementos en la lista
    public int contarTareas() {
        return tareas.size();
    }
}
