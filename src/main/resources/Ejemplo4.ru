# Ejemplo 4: Operaciones lógicas y booleanas
# Demostración de AND, OR, NOT y evaluación de expresiones

# Variables booleanas
verdadero = true;
falso = false;
edad_valida = true;
licencia_vigente = false;
experiencia_suficiente = true;

log "=== OPERACIONES LÓGICAS BÁSICAS ===";
log "Verdadero AND Falso:";
imprime verdadero && falso;

log "Verdadero OR Falso:";
imprime verdadero || falso;

log "NOT Verdadero:";
imprime !verdadero;

log "NOT Falso:";
imprime !falso;

# Evaluación de condiciones múltiples
log "=== EVALUACIÓN DE CONDUCTOR ===";
puede_conducir = edad_valida && licencia_vigente;
imprime "¿Puede conducir?";
imprime puede_conducir;

puede_conducir_profesional = edad_valida && licencia_vigente && experiencia_suficiente;
imprime "¿Puede conducir profesionalmente?";
imprime puede_conducir_profesional;

# Comparaciones numéricas que resultan en booleanos
numero_a = 15;
numero_b = 20;
numero_c = 15;

log "=== COMPARACIONES NUMÉRICAS ===";
log "15 > 20:";
imprime numero_a > numero_b;

log "15 < 20:";
imprime numero_a < numero_b;

log "15 == 15:";
imprime numero_a == numero_c;

log "15 != 20:";
imprime numero_a != numero_b;

log "15 >= 15:";
imprime numero_a >= numero_c;

log "20 <= 15:";
imprime numero_b <= numero_a;

# Operaciones lógicas con comparaciones
log "=== LÓGICA COMPLEJA ===";
en_rango = (numero_a >= 10) && (numero_a <= 20);
imprime "15 está entre 10 y 20:";
imprime en_rango;

fuera_de_rango = (numero_a < 5) || (numero_a > 25);
imprime "15 está fuera del rango 5-25:";
imprime fuera_de_rango;

# Evaluación con short-circuit
log "=== SHORT-CIRCUIT EVALUATION ===";
resultado_and = falso && verdadero;  # No evalúa la segunda expresión
resultado_or = verdadero || falso;   # No evalúa la segunda expresión

imprime "False AND True:";
imprime resultado_and;
imprime "True OR False:";
imprime resultado_or;

# Condiciones complejas en estructuras de control
puntaje = 85;
asistencia = 90;
participacion = true;

if ((puntaje >= 80) && (asistencia >= 85)) {
    if (participacion) {
        log "EXCELENTE: Aprobado con honores";
    } else {
        log "BUENO: Aprobado";
    }
} else if ((puntaje >= 60) || (asistencia >= 70)) {
    log "REGULAR: Aprobado condicionalmente";
} else {
    log "INSUFICIENTE: Reprobado";
}