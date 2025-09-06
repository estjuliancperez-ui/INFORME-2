package practica_laboratorio_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PersonaManager {
    private List<Persona> listaPersonas;

    public PersonaManager() {
        listaPersonas = new ArrayList<>();
    }

    public void agregarPersona(Persona p) {
        listaPersonas.add(p);
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void ordenarPersonas(String metodo, String criterio) {
        if (listaPersonas.isEmpty()) {
            return; // o lanzar excepción si quieres
        }

        Persona[] arr = listaPersonas.toArray(Persona[]::new);

        if (metodo.equalsIgnoreCase("Burbuja")) {
            if (criterio.equalsIgnoreCase("Estatura")) {
                Metodos_Ordenamiento.burbujaEstatura(arr);
            } else if (criterio.equalsIgnoreCase("Edad")) {
                Metodos_Ordenamiento.burbujaEdad(arr);
            }
        } else if (metodo.equalsIgnoreCase("Mergesort")) {
            if (criterio.equalsIgnoreCase("Estatura")) {
                Metodos_Ordenamiento.mergesortEstatura(arr);
            } else if (criterio.equalsIgnoreCase("Edad")) {
                Metodos_Ordenamiento.mergesortEdad(arr);
            }
        }

        // Actualizar la lista con el arreglo ordenado
        listaPersonas = new ArrayList<>(Arrays.asList(arr));
    }
}
