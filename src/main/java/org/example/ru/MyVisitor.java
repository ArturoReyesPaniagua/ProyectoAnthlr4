package org.example.ru;

// La clase MyVisitor extiende el visitor generado por ANTLR para interpretar el lenguaje Ru
public class MyVisitor extends RuBaseVisitor<Object> {
    // Tabla de símbolos para almacenar variables y sus valores
    private final TablaSimbolos tablaSimbolos;
    // Acumulador de salida del programa (para mostrar en GUI o consola)
    private final StringBuilder salida;

    // Constructor: inicializa la tabla de símbolos y la salida
    public MyVisitor() {
        this.tablaSimbolos = new TablaSimbolos();
        this.salida = new StringBuilder();
    }

    // Visita el nodo raíz del programa
    @Override
    public Object visitPrograma(RuParser.ProgramaContext ctx) {
        return visit(ctx.bloque());
    }

    // Visita un bloque de sentencias y ejecuta cada una
    @Override
    public Object visitBloque(RuParser.BloqueContext ctx) {
        Object resultado = null;
        for (RuParser.SentenciaContext sentencia : ctx.sentencia()) {
            resultado = visit(sentencia);  // Ejecuta cada sentencia
        }
        return resultado;
    }

    // Determina el tipo de sentencia y la visita según corresponda
    @Override
    public Object visitSentencia(RuParser.SentenciaContext ctx) {
        if (ctx.asignacion() != null) {
            return visit(ctx.asignacion());
        } else if (ctx.sentencia_if() != null) {
            return visit(ctx.sentencia_if());
        } else if (ctx.sentencia_while() != null) {
            return visit(ctx.sentencia_while());
        } else if (ctx.log() != null) {
            return visit(ctx.log());
        } else if (ctx.imprimir() != null) {
            return visit(ctx.imprimir());
        }
        return null;
    }

    // Asigna el valor evaluado de una expresión a una variable
    @Override
    public Object visitAsignacion(RuParser.AsignacionContext ctx) {
        String varNombre = ctx.ID().getText();
        Object valor = visit(ctx.expr());
        tablaSimbolos.set(varNombre, valor);
        return valor;
    }

    // Maneja condicionales if, else if y else
    @Override
    public Object visitSentencia_if(RuParser.Sentencia_ifContext ctx) {
        // Evalúa la primera condición
        Object condicion = visit(ctx.bloque_condicional(0).expr());
        if (isTrue(condicion)) {
            return visit(ctx.bloque_condicional(0).bloque_de_sentencia());
        }

        // Evalúa condiciones else if
        for (int i = 1; i < ctx.bloque_condicional().size(); i++) {
            condicion = visit(ctx.bloque_condicional(i).expr());
            if (isTrue(condicion)) {
                return visit(ctx.bloque_condicional(i).bloque_de_sentencia());
            }
        }

        // Ejecuta bloque else si existe
        if (ctx.bloque_de_sentencia() != null) {
            return visit(ctx.bloque_de_sentencia());
        }

        return null;
    }

    // Ejecuta un bucle while
    @Override
    public Object visitSentencia_while(RuParser.Sentencia_whileContext ctx) {
        Object resultado = null;
        while (true) {
            Object condicion = visit(ctx.expr());
            if (!isTrue(condicion)) {
                break;
            }
            resultado = visit(ctx.bloque_de_sentencia());
        }
        return resultado;
    }

    // Visita un bloque o una única sentencia
    @Override
    public Object visitBloque_de_sentencia(RuParser.Bloque_de_sentenciaContext ctx) {
        if (ctx.bloque() != null) {
            return visit(ctx.bloque());
        } else if (ctx.sentencia() != null) {
            return visit(ctx.sentencia());
        }
        return null;
    }

    // Muestra un valor por consola y lo añade a la salida
    @Override
    public Object visitLog(RuParser.LogContext ctx) {
        Object valor = visit(ctx.expr());
        String texto = toString(valor);
        salida.append(texto).append("\n");
        System.out.println(texto);
        return valor;
    }

    // Imprime un valor por consola (idéntico a log)
    @Override
    public Object visitImprimir(RuParser.ImprimirContext ctx) {
        Object valor = visit(ctx.expr());
        String texto = toString(valor);
        salida.append(texto).append("\n");
        System.out.println(texto);
        return valor;
    }

    // Potencia: expr ^ expr
    @Override
    public Object visitPowExpr(RuParser.PowExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        Object derecha = visit(ctx.expr(1));

        if (isNumber(izquierda) && isNumber(derecha)) {
            double i = toDouble(izquierda);
            double d = toDouble(derecha);
            double resultado = Math.pow(i, d);

            if (resultado == Math.floor(resultado) && !Double.isInfinite(resultado)) {
                return (int) resultado;
            }
            return resultado;
        }

        throw new RuntimeException("Operación ^ requiere números");
    }

    // Negación unaria: -expr
    @Override
    public Object visitMenosUnarioExpr(RuParser.MenosUnarioExprContext ctx) {
        Object valor = visit(ctx.expr());

        if (isNumber(valor)) {
            if (valor instanceof Integer) {
                return -(Integer) valor;
            } else {
                return -(Double) valor;
            }
        }

        throw new RuntimeException("Operación - unaria requiere un número");
    }

    // Negación lógica: !expr
    @Override
    public Object visitNotExpr(RuParser.NotExprContext ctx) {
        Object valor = visit(ctx.expr());
        return !isTrue(valor);
    }

    // Multiplicación, división, módulo: expr * expr | / | %
    @Override
    public Object visitMultiplicacionExpr(RuParser.MultiplicacionExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        Object derecha = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (isNumber(izquierda) && isNumber(derecha)) {
            double i = toDouble(izquierda);
            double d = toDouble(derecha);
            double resultado;

            switch (op) {
                case "*": resultado = i * d; break;
                case "/":
                    if (d == 0) throw new RuntimeException("División por cero");
                    resultado = i / d;
                    break;
                case "%":
                    if (d == 0) throw new RuntimeException("Módulo por cero");
                    resultado = i % d;
                    break;
                default: throw new RuntimeException("Operador desconocido: " + op);
            }

            if (izquierda instanceof Integer && derecha instanceof Integer &&
                    resultado == Math.floor(resultado)) {
                return (int) resultado;
            }
            return resultado;
        }

        throw new RuntimeException("Operación " + op + " requiere números");
    }

    // Suma o resta: expr + expr | -
    @Override
    public Object visitAditivaExpr(RuParser.AditivaExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        Object derecha = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (isNumber(izquierda) && isNumber(derecha)) {
            double i = toDouble(izquierda);
            double d = toDouble(derecha);
            double resultado;

            switch (op) {
                case "+": resultado = i + d; break;
                case "-": resultado = i - d; break;
                default: throw new RuntimeException("Operador desconocido: " + op);
            }

            if (izquierda instanceof Integer && derecha instanceof Integer &&
                    resultado == Math.floor(resultado)) {
                return (int) resultado;
            }
            return resultado;
        }

        throw new RuntimeException("Operación " + op + " requiere números");
    }

    // Comparaciones relacionales: >, <, >=, <=
    @Override
    public Object visitRelacionalExpr(RuParser.RelacionalExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        Object derecha = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (isNumber(izquierda) && isNumber(derecha)) {
            double i = toDouble(izquierda);
            double d = toDouble(derecha);

            switch (op) {
                case ">": return i > d;
                case "<": return i < d;
                case ">=": return i >= d;
                case "<=": return i <= d;
                default: throw new RuntimeException("Operador relacional desconocido: " + op);
            }
        }

        throw new RuntimeException("Comparación " + op + " requiere números");
    }

    // Comparación de igualdad: == o !=
    @Override
    public Object visitIgualdadExpr(RuParser.IgualdadExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        Object derecha = visit(ctx.expr(1));
        String op = ctx.op.getText();

        boolean igual = objectsEqual(izquierda, derecha);

        switch (op) {
            case "==": return igual;
            case "!=": return !igual;
            default: throw new RuntimeException("Operador de igualdad desconocido: " + op);
        }
    }

    // Operador lógico AND con evaluación corta
    @Override
    public Object visitAndExpr(RuParser.AndExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        if (!isTrue(izquierda)) return false;
        return isTrue(visit(ctx.expr(1)));
    }

    // Operador lógico OR con evaluación corta
    @Override
    public Object visitOrExpr(RuParser.OrExprContext ctx) {
        Object izquierda = visit(ctx.expr(0));
        if (isTrue(izquierda)) return true;
        return isTrue(visit(ctx.expr(1)));
    }

    // Expresión que es un átomo
    @Override
    public Object visitAtomExpr(RuParser.AtomExprContext ctx) {
        return visit(ctx.atomo());
    }

    // Paréntesis: (expr)
    @Override
    public Object visitParExpr(RuParser.ParExprContext ctx) {
        return visit(ctx.expr());
    }

    // Valor numérico (int o double)
    @Override
    public Object visitNumberAtom(RuParser.NumberAtomContext ctx) {
        String texto = ctx.getText();
        if (texto.contains(".")) {
            return Double.parseDouble(texto);
        } else {
            return Integer.parseInt(texto);
        }
    }

    // Valor booleano: true o false
    @Override
    public Object visitBooleanAtom(RuParser.BooleanAtomContext ctx) {
        return ctx.TRUE() != null;
    }

    // Acceso a variable
    @Override
    public Object visitIdAtom(RuParser.IdAtomContext ctx) {
        String varNombre = ctx.ID().getText();
        Object valor = tablaSimbolos.get(varNombre);
        if (valor == null) {
            throw new RuntimeException("Variable no definida: " + varNombre);
        }
        return valor;
    }

    // Cadena de texto con caracteres especiales
    @Override
    public Object visitStringAtom(RuParser.StringAtomContext ctx) {
        String texto = ctx.STRING().getText();
        return texto.substring(1, texto.length() - 1)
                .replace("\\n", "\n")
                .replace("\\t", "\t")
                .replace("\\r", "\r")
                .replace("\\\"", "\"")
                .replace("\\\\", "\\");
    }

    // Valor nulo (nil)
    @Override
    public Object visitNilAtom(RuParser.NilAtomContext ctx) {
        return null;
    }

    // Utilidad: determina si un valor es verdadero según su tipo
    private boolean isTrue(Object obj) {
        if (obj == null) return false;
        if (obj instanceof Boolean) return (Boolean) obj;
        if (obj instanceof Integer) return (Integer) obj != 0;
        if (obj instanceof Double) return (Double) obj != 0.0;
        if (obj instanceof String) return !((String) obj).isEmpty();
        return true;
    }

    // Verifica si un objeto es numérico
    private boolean isNumber(Object obj) {
        return obj instanceof Integer || obj instanceof Double;
    }

    // Convierte un número a double
    private double toDouble(Object obj) {
        if (obj instanceof Integer) return ((Integer) obj).doubleValue();
        if (obj instanceof Double) return (Double) obj;
        throw new RuntimeException("No es un número: " + obj);
    }

    // Convierte un objeto a String con formato especial
    private String toString(Object obj) {
        if (obj == null) return "nil";
        if (obj instanceof String) return (String) obj;
        if (obj instanceof Boolean || obj instanceof Integer) return obj.toString();
        if (obj instanceof Double) {
            double d = (Double) obj;
            if (d == Math.floor(d) && !Double.isInfinite(d)) return String.valueOf((int) d);
            return Double.toString(d);
        }
        return obj.toString();
    }

    // Compara igualdad de dos objetos (con conversión de números)
    private boolean objectsEqual(Object izquierda, Object derecha) {
        if (izquierda == null && derecha == null) return true;
        if (izquierda == null || derecha == null) return false;

        if (isNumber(izquierda) && isNumber(derecha)) {
            return toDouble(izquierda) == toDouble(derecha);
        }

        return izquierda.equals(derecha);
    }

    // Devuelve la salida generada
    public String getSalida() {
        return salida.toString();
    }

    // Limpia la salida anterior
    public void limpiarSalida() {
        salida.setLength(0);
    }

    // Permite acceder a la tabla de símbolos externa
    public TablaSimbolos getTablaSimbolos() {
        return tablaSimbolos;
    }

}
