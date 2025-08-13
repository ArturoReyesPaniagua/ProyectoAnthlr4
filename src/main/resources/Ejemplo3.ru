# Ejemplo 3: Bucles while con diferentes patrones
# Contadores, acumuladores y condiciones de parada

log "=== CONTADOR SIMPLE ===";
contador = 1;
while (contador <= 5) {
    imprime contador;
    contador = contador + 1;
}

log "=== SUMA ACUMULATIVA ===";
numero = 1;
suma_total = 0;
while (numero <= 10) {
    suma_total = suma_total + numero;
    log "Sumando:";
    imprime numero;
    log "Total acumulado:";
    imprime suma_total;
    numero = numero + 1;
}

log "=== TABLA DE MULTIPLICAR ===";
multiplicando = 7;
multiplicador = 1;
while (multiplicador <= 12) {
    resultado = multiplicando * multiplicador;
    imprime multiplicando;
    log " x ";
    imprime multiplicador;
    log " = ";
    imprime resultado;
    multiplicador = multiplicador + 1;
}

log "=== CONTADOR REGRESIVO ===";
cuenta_regresiva = 10;
while (cuenta_regresiva > 0) {
    imprime cuenta_regresiva;
    cuenta_regresiva = cuenta_regresiva - 1;
}
log "¡DESPEGUE!";

log "=== BÚSQUEDA DE NÚMERO ===";
objetivo = 64;
intento = 1;
encontrado = false;
while (!encontrado && (intento <= 100)) {
    cuadrado = intento * intento;
    if (cuadrado == objetivo) {
        encontrado = true;
        log "¡Encontrado!";
        imprime intento;
        log " al cuadrado es ";
        imprime objetivo;
    } else {
        intento = intento + 1;
    }
}

if (!encontrado) {
    log "No se encontró la raíz cuadrada";
}