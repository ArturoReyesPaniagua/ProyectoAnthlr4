# Ejemplo 1: Variables y operaciones aritméticas básicas
# Declaración de variables de diferentes tipos

entero = 42;
decimal = 3.14159;
texto = "Hola Mundo";

# Operaciones aritméticas
suma = entero + 10;
producto = decimal * 2;
potencia = 2 ^ 3;
division = entero / 4;
modulo = entero % 5;

# Mostrar resultados
log "=== VARIABLES BÁSICAS ===";
imprime entero;
imprime decimal;
log texto;

log "=== OPERACIONES ===";
imprime suma;
imprime producto;
imprime potencia;
imprime division;
imprime modulo;

# Operaciones combinadas
resultado_complejo = (entero + decimal) * 2 - 5;
imprime resultado_complejo;