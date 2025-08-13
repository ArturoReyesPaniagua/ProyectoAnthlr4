# TRADUCTOR DEL LENGUAJE RU

**Alejandro Martínez Guzmán - 2193077102**
**Arturo Reyes Paniagua - 2193035784**
**Tarea 4 - ANTLR**

---

## DESCRIPCIÓN

Este proyecto implementa un traductor para el lenguaje de programación **Ru** utilizando **ANTLR4** (ANother Tool for Language Recognition) y **Java Swing** para la interfaz gráfica. El traductor permite ejecutar programas escritos en Ru que incluyen variables, operaciones aritméticas, estructuras de control y entrada/salida básica.

---

## CARACTERÍSTICAS DEL LENGUAJE RU

- Declaración de variables con asignación directa (`var = valor;`)
- Tipos de datos: enteros, decimales, booleanos, cadenas, `nil`
- Operaciones aritméticas: `+`, `-`, `*`, `/`, `%`, `^` (potencia)
- Operaciones relacionales: `>`, `<`, `>=`, `<=`, `==`, `!=`
- Operaciones lógicas: `&&`, `||`, `!` (negación)
- Estructuras de control: `if/else`, `while`
- Entrada/salida: `log`, `imprime`
- Comentarios con `#` (hasta fin de línea)

---

## REQUISITOS DEL SISTEMA

- Java 11 o superior
- Maven 3.6 o superior (recomendado)
- IntelliJ IDEA (opcional pero recomendado)
- ANTLR4 4.13.1

---

## INSTALACIÓN Y CONFIGURACIÓN

### 1. Usando Maven (Recomendado)

```bash
# a) Abrir terminal en el directorio del proyecto
# b) Generar clases ANTLR
mvn clean antlr4:antlr4

# c) Compilar el proyecto
mvn compile

# d) Ejecutar la aplicación
mvn exec:java
```
## ESTRUCTURA DE ARCHIVOS
```bash
proyecto-ru/
├── pom.xml                     # Configuración Maven
├── src/main/antlr4/Ru.g4      # Gramática ANTLR del lenguaje Ru
├── src/main/java/
│   ├── Main.java               # Clase principal
│   ├── RuTraductor.java       # Traductor principal
│   ├── MyVisitor.java        # Implementación del visitor
│   ├── TablaSimbolos.java        # Tabla de símbolos
│   └── TraductorGUI.java  # Interfaz gráfica
├── ejemplos/                   # Programas de ejemplo en Ru
│   ├── ejemplo1.ru
│   ├── ejemplo2.ru
│   ├── ejemplo3.ru
│   ├── ejemplo4.ru
│   └── ejemplo5.ru
├── target/generated-sources/   # Clases generadas por ANTLR
└── README.md                   # Este archivo
```
---

## FUNCIONES DE LA INTERFAZ GRÁFICA

```bash
• Ctrl+N: Nuevo archivo
• Ctrl+O: Abrir archivo
• F5: Ejecutar código
• Ctrl+S: Guardar resultado
• Menú Ayuda → Ejemplos: Cargar ejemplos predefinidos
• Editor con números de línea y syntax highlighting básico
• Panel dividido ajustable
```