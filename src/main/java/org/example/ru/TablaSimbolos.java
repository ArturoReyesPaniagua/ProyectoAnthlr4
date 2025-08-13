package org.example.ru;

import java.util.HashMap;
import java.util.Map;

// Clase que representa una tabla de símbolos simple.
// Se usa para almacenar variables y sus valores durante la ejecución del lenguaje Ru.
public class TablaSimbolos {

    // Mapa que asocia nombres de variables (String) con sus valores (Object)
    private final Map<String, Object> variables;

    // Constructor: inicializa la tabla como un HashMap vacío
    public TablaSimbolos() {
        this.variables = new HashMap<>();
    }

    // Metodo para asignar un valor a una variable
    // Si la variable ya existe, su valor será sobrescrito
    public void set(String nombre, Object valor) {
        variables.put(nombre, valor);
    }

    // Metodo para obtener el valor de una variable
    // Si no existe, retornará null
    public Object get(String nombre) {
        return variables.get(nombre);
    }

    // Devuelve el número total de variables almacenadas en la tabla
    public int size() {
        return variables.size();
    }
}
