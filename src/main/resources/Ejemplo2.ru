# Ejemplo 2: Estructuras condicionales
# Demonstración de if/else con múltiples condiciones

edad = 25;
salario = 50000;
experiencia = 3;

log "=== EVALUACIÓN DE EMPLEADO ===";
imprime "Edad:";
imprime edad;
imprime "Salario:";
imprime salario;
imprime "Años de experiencia:";
imprime experiencia;

# Condicional simple
if (edad >= 18) {
    log "Mayor de edad - OK";
} else {
    log "Menor de edad - No apto";
}

# Condicionales anidadas
if (edad >= 21) {
    if (experiencia >= 2) {
        if (salario >= 40000) {
            log "APROBADO: Cumple todos los requisitos";
        } else {
            log "RECHAZADO: Salario insuficiente";
        }
    } else {
        log "RECHAZADO: Experiencia insuficiente";
    }
} else {
    log "RECHAZADO: Muy joven";
}

# Múltiples else if
categoria = "";
if (salario >= 80000) {
    categoria = "Senior";
} else if (salario >= 50000) {
    categoria = "Semi-Senior";
} else if (salario >= 30000) {
    categoria = "Junior";
} else {
    categoria = "Trainee";
}

log "Categoría asignada:";
imprime categoria;

# Condiciones lógicas complejas
apto_para_promocion = (edad >= 25) && (experiencia >= 3) && (salario >= 45000);
if (apto_para_promocion) {
    log "APTO PARA PROMOCIÓN";
} else {
    log "NO APTO PARA PROMOCIÓN";
}