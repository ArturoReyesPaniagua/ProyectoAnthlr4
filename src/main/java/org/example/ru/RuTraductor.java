package org.example.ru;

// Importaciones necesarias de ANTLR
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

// Clase encargada de traducir y ejecutar código en el lenguaje Ru
public class RuTraductor {
    // Visitor que interpreta el árbol sintáctico
    private final MyVisitor visitor;

    // Acumulador de salida (mensajes, resultados, errores)
    private final StringBuilder salida;

    // Bandera para indicar si hubo errores durante el análisis
    private boolean errores;

    // Constructor: inicializa el visitor, el buffer de salida y el estado de errores
    public RuTraductor() {
        this.visitor = new MyVisitor();     // Instancia del Visitor definido por el usuario
        this.salida = new StringBuilder();  // Donde se acumulan mensajes de error
        this.errores = false;               // Al principio no hay errores
    }

    // Método principal que traduce y ejecuta el código Ru
    public String traductor(String code) {
        try {
            salida.setLength(0);        // Limpia salida anterior
            errores = false;            // Reinicia errores
            visitor.limpiarSalida();    // Limpia salida del visitor

            // Convierte el código fuente en un flujo de caracteres
            CharStream entrada = CharStreams.fromString(code);

            // Crear el lexer (análisis léxico)
            RuLexer lexer = new RuLexer(entrada);
            lexer.removeErrorListeners();                  // Elimina listeners por defecto
            lexer.addErrorListener(new RuErrorListener()); // Agrega listener personalizado

            // Flujo de tokens generado por el lexer
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            // Crear el parser (análisis sintáctico)
            RuParser parser = new RuParser(tokens);
            parser.removeErrorListeners();                  // Quita errores estándar
            parser.addErrorListener(new RuErrorListener()); // Listener personalizado

            // Punto de entrada: genera el árbol sintáctico desde la regla 'programa'
            ParseTree arbol = parser.programa();

            // Si hubo errores en análisis léxico o sintáctico, se reporta
            if (errores) {
                return "Error en el análisis léxico o sintáctico.\n" + salida.toString();
            }

            // Ejecuta el árbol sintáctico con el visitor personalizado
            visitor.visit(arbol);

            // Obtiene el resultado generado por el visitor
            String resultaldo = visitor.getSalida();

            // Si no hubo salida explícita, se muestra un mensaje por defecto
            if (resultaldo.isEmpty()) {
                resultaldo = "Programa ejecutado sin salida.";
            }

            return resultaldo;

        } catch (Exception e) {
            // Captura cualquier excepción inesperada
            return "Error durante la traducción: " + e.getMessage();
        }
    }

    // Clase interna que detecta errores de sintaxis durante el análisis léxico/sintáctico
    private class RuErrorListener extends BaseErrorListener {
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer,
                                Object offendingSymbol,
                                int line, int charPositionInLine,
                                String msg, RecognitionException e) {
            errores = true; // Marca que hubo un error
            // Agrega el mensaje de error a la salida
            salida.append("Error en línea ").append(line)
                    .append(":").append(charPositionInLine)
                    .append(" - ").append(msg).append("\n");
        }
    }

    // Devuelve información útil para depuración del traductor
    public String getDebugInfo() {
        return "=== INFORMACIÓN DEL TRADUCTOR ===\n" +
                "Estado: " + (errores ? "Con errores" : "OK") + "\n" +
                "Visitor: " + visitor.getClass().getSimpleName() + "\n" +
                "Variables en memoria: " + visitor.getTablaSimbolos().size() + "\n";
    }
}
