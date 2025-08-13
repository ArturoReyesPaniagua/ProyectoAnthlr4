package org.example.ru;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Clase principal que implementa la interfaz gráfica de usuario para el traductor
 * del lenguaje Ru. Proporciona un editor de código con syntax highlighting básico,
 * área de resultados, y funcionalidades de carga/guardado de archivos.
 */
public class TraductorGUI extends JFrame {

    // ============== COMPONENTES DE LA INTERFAZ ==============

    /**
     * Área de texto donde el usuario escribe el código Ru
     */
    private JTextArea areaCodigo;

    /**
     * Área de texto que muestra los resultados de la ejecución
     */
    private JTextArea areaResultado;

    /**
     * Botón para cargar archivos .ru desde el sistema
     */
    private JButton botonCargar;

    /**
     * Botón para ejecutar el código escrito
     */
    private JButton botonEjecutar;

    /**
     * Botón para guardar los resultados en un archivo
     */
    private JButton botonGuardar;

    /**
     * Botón para limpiar todas las áreas de texto
     */
    private JButton botonLimpiar;

    /**
     * Botón para crear un nuevo archivo/proyecto
     */
    private JButton botonNuevo;

    /**
     * Etiqueta que muestra el estado actual de la aplicación
     */
    private JLabel etiquetaEstado;

    /**
     * Componente para seleccionar archivos del sistema
     */
    private JFileChooser selectorArchivos;

    // ============== VARIABLES DE ESTADO ==============

    /**
     * Referencia al archivo actualmente abierto
     */
    private File archivoActual;

    /**
     * Indica si el código ha sido modificado desde la última vez que se guardó
     */
    private boolean esModificado = false;

    /**
     * Constructor principal que inicializa todos los componentes de la GUI
     * y configura la ventana principal de la aplicación.
     */
    public TraductorGUI() {
        // Inicializar todos los componentes de la interfaz
        inicializarComponentes();

        // Configurar el diseño y layout de la ventana
        configurarDiseno();

        // Configurar los eventos y listeners de los componentes
        configurarEventos();

        // Configurar la barra de menú
        configurarBarraMenu();

        // Configuración básica de la ventana principal
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Traductor Lenguaje Ru");
        setSize(1200, 800);
        setLocationRelativeTo(null); // Centrar la ventana en la pantalla

        // Mostrar código de ejemplo al iniciar la aplicación
        mostarBienvenida();
    }

    /**
     * Inicializa todos los componentes de la interfaz gráfica,
     * incluyendo áreas de texto, botones y selectores de archivos.
     */
    private void inicializarComponentes() {
        // ========== CONFIGURACIÓN DEL ÁREA DE CÓDIGO ==========
        // Crear área de código con características de editor
        areaCodigo = new JTextArea(20, 40);
        areaCodigo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14)); // Fuente monoespaciada para código
        areaCodigo.setTabSize(4); // Tamaño de tabulación
        areaCodigo.setLineWrap(false); // No hacer wrap de líneas automáticamente

        // Tema oscuro para el editor de código
        areaCodigo.setBackground(new Color(43, 43, 43)); // Fondo gris oscuro
        areaCodigo.setForeground(new Color(169, 183, 198)); // Texto gris claro
        areaCodigo.setCaretColor(Color.WHITE); // Cursor blanco
        areaCodigo.setSelectionColor(new Color(38, 79, 120)); // Color de selección azul

        // ========== CONFIGURACIÓN DEL ÁREA DE RESULTADOS ==========
        // Crear área de resultados (solo lectura)
        areaResultado = new JTextArea(20, 40);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        areaResultado.setEditable(false); // Solo lectura

        // Tema claro para los resultados
        areaResultado.setBackground(new Color(248, 248, 242)); // Fondo beige claro
        areaResultado.setForeground(new Color(68, 68, 68)); // Texto gris oscuro

        // ========== CREACIÓN DE BOTONES PRINCIPALES ==========
        botonCargar = new JButton("Cargar Archivo");
        botonEjecutar = new JButton("Ejecutar");
        botonGuardar = new JButton("Guardar Resultado");
        botonLimpiar = new JButton("Limpiar");
        botonNuevo = new JButton("Nuevo");

        // Aplicar estilos personalizados a cada botón con colores distintivos
        estiloBoton(botonCargar, new Color(52, 152, 219));   // Azul - Cargar
        estiloBoton(botonEjecutar, new Color(46, 204, 113));  // Verde - Ejecutar
        estiloBoton(botonGuardar, new Color(155, 89, 182));   // Morado - Guardar
        estiloBoton(botonLimpiar, new Color(231, 76, 60));    // Rojo - Limpiar
        estiloBoton(botonNuevo, new Color(241, 196, 15));     // Amarillo - Nuevo

        // ========== CONFIGURACIÓN DE BARRA DE ESTADO ==========
        etiquetaEstado = new JLabel("Listo");
        etiquetaEstado.setBorder(new EmptyBorder(5, 10, 5, 10)); // Padding interno

        // ========== CONFIGURACIÓN DEL SELECTOR DE ARCHIVOS ==========
        selectorArchivos = new JFileChooser();
        // Filtrar solo archivos con extensión .ru
        selectorArchivos.setFileFilter(new FileNameExtensionFilter("Archivos Ru (*.ru)", "ru"));
    }

    /**
     * Configura el diseño general de la ventana utilizando diferentes layouts
     * y organizando los componentes en paneles estructurados.
     */
    private void configurarDiseno() {
        // Layout principal de la ventana (BorderLayout con espaciado)
        setLayout(new BorderLayout(10, 10));

        // Panel principal con padding alrededor de todos los elementos
        JPanel panelprincipal = new JPanel(new BorderLayout(10, 10));
        panelprincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Crear y obtener los paneles secundarios
        JPanel botonPanel = crearPanelBotones();
        JSplitPane dividirPanel = crearPanelDividido();

        // Ensamblar el layout final
        panelprincipal.add(botonPanel, BorderLayout.NORTH);      // Botones en la parte superior
        panelprincipal.add(dividirPanel, BorderLayout.CENTER);   // Áreas de código y resultado en el centro
        panelprincipal.add(etiquetaEstado, BorderLayout.SOUTH);  // Barra de estado en la parte inferior

        // Agregar el panel principal a la ventana
        add(panelprincipal);
    }

    /**
     * Crea el panel que contiene todos los botones de acción principal.
     *
     * @return JPanel configurado con los botones principales
     */
    private JPanel crearPanelBotones() {
        // Panel con layout horizontal para los botones
        JPanel botonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        botonPanel.setBackground(new Color(40, 38, 38)); // Fondo oscuro
        botonPanel.setBorder(new TitledBorder("Acciones")); // Borde con título

        // Agregar botones en orden lógico de uso
        botonPanel.add(botonNuevo);
        botonPanel.add(botonCargar);
        botonPanel.add(botonEjecutar);
        botonPanel.add(botonGuardar);
        botonPanel.add(botonLimpiar);

        return botonPanel;
    }

    /**
     * Crea el panel dividido que contiene las áreas de código y resultados.
     *
     * @return JSplitPane configurado con ambas áreas
     */
    private JSplitPane crearPanelDividido() {
        // ========== PANEL IZQUIERDO - EDITOR DE CÓDIGO ==========
        JPanel codigoPanel = new JPanel(new BorderLayout());
        codigoPanel.setBorder(new TitledBorder("Código Ru"));

        // Crear numeración de líneas y scroll para el editor
        JTextArea numerosLineas = crearNumerosLineas();
        JScrollPane codigoScrollPanel = new JScrollPane(areaCodigo);
        codigoScrollPanel.setRowHeaderView(numerosLineas); // Números de línea a la izquierda
        codigoScrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        codigoPanel.add(codigoScrollPanel, BorderLayout.CENTER);

        // ========== PANEL DERECHO - ÁREA DE RESULTADOS ==========
        JPanel resultadoPanel = new JPanel(new BorderLayout());
        resultadoPanel.setBorder(new TitledBorder("Resultado de Ejecución"));

        JScrollPane resultadoScrollPane = new JScrollPane(areaResultado);
        resultadoScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        resultadoPanel.add(resultadoScrollPane, BorderLayout.CENTER);

        // ========== CONFIGURACIÓN DEL SPLIT PANE ==========
        JSplitPane dividirPanel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, codigoPanel, resultadoPanel);
        dividirPanel.setDividerLocation(600); // Posición inicial del divisor
        dividirPanel.setResizeWeight(0.5); // Ambos paneles se redimensionan proporcionalmente

        return dividirPanel;
    }

    /**
     * Crea el componente de numeración de líneas que se sincroniza
     * automáticamente con el contenido del área de código.
     *
     * @return JTextArea configurada para mostrar números de línea
     */
    private JTextArea crearNumerosLineas() {
        // Crear área de números de línea
        JTextArea numeroLineas = new JTextArea("1");
        numeroLineas.setBackground(new Color(60, 60, 60)); // Fondo gris medio
        numeroLineas.setForeground(new Color(128, 128, 128)); // Texto gris claro
        numeroLineas.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        numeroLineas.setEditable(false); // No editable
        numeroLineas.setMargin(new Insets(0, 5, 0, 5)); // Márgenes internos

        // ========== SINCRONIZACIÓN AUTOMÁTICA CON EL CÓDIGO ==========
        // Listener que actualiza los números cuando cambia el código
        areaCodigo.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                actualizarNumeroLineas();
                setEsModificado(true); // Marcar como modificado
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                actualizarNumeroLineas();
                setEsModificado(true); // Marcar como modificado
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                actualizarNumeroLineas(); // Solo actualizar números, no marcar como modificado
            }

            /**
             * Actualiza la numeración de líneas basándose en el contenido actual del código
             */
            private void actualizarNumeroLineas() {
                String text = areaCodigo.getText();
                int lines = text.split("\n").length; // Contar líneas
                StringBuilder sb = new StringBuilder();

                // Generar numeración secuencial
                for (int i = 1; i <= lines; i++) {
                    sb.append(i).append("\n");
                }
                numeroLineas.setText(sb.toString());
            }
        });

        return numeroLineas;
    }

    /**
     * Configura todos los event listeners para botones y atajos de teclado.
     */
    private void configurarEventos() {
        // ========== LISTENERS DE BOTONES ==========
        botonNuevo.addActionListener(e -> nuevoArchivo());
        botonCargar.addActionListener(e -> cargarArchivo());
        botonEjecutar.addActionListener(e -> ejecutarCodigo());
        botonGuardar.addActionListener(e -> guardarResultado());
        botonLimpiar.addActionListener(e -> limpiarTodo());

        // Configurar atajos de teclado
        AtajosTeclado();
    }

    /**
     * Configura los atajos de teclado para las funciones principales de la aplicación.
     */
    private void AtajosTeclado() {
        // Obtener mapas de entrada y acción de la ventana principal
        InputMap entradaMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap accionMap = getRootPane().getActionMap();

        // ========== CTRL+N - NUEVO ARCHIVO ==========
        entradaMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK), "new");
        accionMap.put("new", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nuevoArchivo();
            }
        });

        // ========== CTRL+O - ABRIR ARCHIVO ==========
        entradaMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK), "open");
        accionMap.put("open", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarArchivo();
            }
        });

        // ========== F5 - EJECUTAR CÓDIGO ==========
        entradaMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0), "execute");
        accionMap.put("execute", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarCodigo();
            }
        });

        // ========== CTRL+S - GUARDAR RESULTADO ==========
        entradaMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK), "save");
        accionMap.put("save", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarResultado();
            }
        });
    }

    /**
     * Configura la barra de menú principal con todas sus opciones y submenús.
     */
    private void configurarBarraMenu() {
        JMenuBar menuBar = new JMenuBar();

        // ========== MENÚ ARCHIVO ==========
        JMenu archivoMenu = new JMenu("Archivo");
        archivoMenu.add(createMenuElemento("Nuevo", KeyEvent.VK_N, e -> nuevoArchivo()));
        archivoMenu.add(createMenuElemento("Abrir", KeyEvent.VK_O, e -> cargarArchivo()));
        archivoMenu.addSeparator(); // Línea separadora
        archivoMenu.add(createMenuElemento("Guardar Resultado", KeyEvent.VK_S, e -> guardarResultado()));
        archivoMenu.addSeparator();
        archivoMenu.add(createMenuElemento("Salir", KeyEvent.VK_Q, e -> System.exit(0)));

        // ========== MENÚ EJECUTAR ==========
        JMenu correrMenu = new JMenu("Ejecutar");
        correrMenu.add(createMenuElemento("Ejecutar Código", KeyEvent.VK_F5, e -> ejecutarCodigo()));
        correrMenu.add(createMenuElemento("Limpiar Resultado", 0, e -> areaResultado.setText("")));

        // ========== MENÚ AYUDA ==========
        JMenu ayudaMenu = new JMenu("Ayuda");
        ayudaMenu.add(createMenuElemento("Acerca de", 0, e -> mostarAcercaDe()));
        ayudaMenu.add(createMenuElemento("Ejemplos", 0, e -> mostarEjemplos()));

        // Agregar menús a la barra principal
        menuBar.add(archivoMenu);
        menuBar.add(correrMenu);
        menuBar.add(ayudaMenu);

        // Establecer la barra de menú en la ventana
        setJMenuBar(menuBar);
    }

    /**
     * Crea un elemento de menú con texto, acelerador y acción asociada.
     *
     * @param text        Texto a mostrar en el menú
     * @param accelerator Tecla aceleradora (0 si no hay)
     * @param action      Acción a ejecutar cuando se selecciona
     * @return JMenuItem configurado
     */
    private JMenuItem createMenuElemento(String text, int accelerator, ActionListener action) {
        JMenuItem elemento = new JMenuItem(text);

        // Configurar atajo de teclado si se especifica
        if (accelerator != 0) {
            elemento.setAccelerator(KeyStroke.getKeyStroke(accelerator, KeyEvent.CTRL_DOWN_MASK));
        }

        // Agregar la acción
        elemento.addActionListener(action);
        return elemento;
    }

    /**
     * Aplica un estilo visual personalizado a un botón, incluyendo colores y efectos hover.
     *
     * @param button Botón a estilizar
     * @param color  Color base del botón
     */
    private void estiloBoton(JButton button, Color color) {
        // Configuración visual básica
        button.setBackground(color);
        button.setForeground(Color.WHITE); // Texto blanco
        button.setFocusPainted(false); // Sin borde de foco
        button.setBorderPainted(false); // Sin borde
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        button.setPreferredSize(new Dimension(150, 35));

        // ========== EFECTOS HOVER ==========
        // Cambiar color cuando el mouse pasa por encima
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter()); // Color más brillante
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color); // Color original
            }
        });
    }

    /**
     * Crea un nuevo archivo limpiando todas las áreas y reiniciando el estado.
     * Solicita confirmación si hay cambios sin guardar.
     */
    private void nuevoArchivo() {
        // Verificar si hay cambios sin guardar
        if (esModificado && !confirmarDescarte()) {
            return; // El usuario canceló la operación
        }

        // Limpiar todo el contenido
        areaCodigo.setText("");
        areaResultado.setText("");
        archivoActual = null;
        setEsModificado(false);

        // Actualizar interfaz
        actualizarEstado("Nuevo archivo creado");
        setTitle("Traductor Lenguaje Ru - Nuevo archivo");
    }

    /**
     * Abre un diálogo para seleccionar y cargar un archivo .ru del sistema.
     * Solicita confirmación si hay cambios sin guardar.
     */
    private void cargarArchivo() {
        // Verificar cambios sin guardar
        if (esModificado && !confirmarDescarte()) {
            return;
        }

        // Mostrar diálogo de selección de archivo
        int resultado = selectorArchivos.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = selectorArchivos.getSelectedFile();
            try {
                // Leer contenido completo del archivo
                String contenido = new String(Files.readAllBytes(Paths.get(archivo.getPath())));

                // Cargar contenido en el editor
                areaCodigo.setText(contenido);
                archivoActual = archivo;
                setEsModificado(false); // Marcar como no modificado

                // Actualizar interfaz
                actualizarEstado("Archivo cargado: " + archivo.getName());
                setTitle("Traductor Lenguaje Ru - " + archivo.getName());
                areaResultado.setText(""); // Limpiar resultados previos

            } catch (IOException ex) {
                mostarError("Error al cargar el archivo: " + ex.getMessage());
            }
        }
    }

    /**
     * Ejecuta el código Ru escrito en el área de código utilizando el traductor.
     * Maneja errores y actualiza el área de resultados con la salida.
     */
    private void ejecutarCodigo() {
        String codigo = areaCodigo.getText().trim();

        // Verificar que haya código para ejecutar
        if (codigo.isEmpty()) {
            mostrarWarning("No hay código para ejecutar");
            return;
        }

        try {
            // Actualizar estado y deshabilitar botón durante ejecución
            actualizarEstado("Ejecutando código...");
            botonEjecutar.setEnabled(false);

            // Ejecutar el código usando el simulador
            String resultado = ejecutarSimulador(codigo);

            // Mostrar resultado en el área correspondiente
            areaResultado.setText(resultado);
            actualizarEstado("Ejecución completada");

        } catch (Exception ex) {
            // Manejar errores de ejecución
            String error = "Error durante la ejecución:\n" + ex.getMessage();
            areaResultado.setText(error);
            actualizarEstado("Error en la ejecución");
            mostarError(ex.getMessage());

        } finally {
            // Siempre rehabilitar el botón
            botonEjecutar.setEnabled(true);
        }
    }

    /**
     * Ejecuta el código Ru utilizando la clase RuTraductor y formatea la salida.
     *
     * @param code Código fuente en lenguaje Ru
     * @return String con la salida formateada de la ejecución
     */
    private String ejecutarSimulador(String code) {
        try {
            // Crear instancia del traductor de Ru
            RuTraductor traductor = new RuTraductor();

            // Ejecutar el código y obtener resultado
            String resultado = traductor.traductor(code);

            // ========== FORMATEAR LA SALIDA ==========
            StringBuilder salida = new StringBuilder();
            salida.append("=== RESULTADO DE EJECUCIÓN ===\n\n");

            // Mostrar el código fuente
            salida.append("Código fuente:\n");
            salida.append(code).append("\n\n");

            // Mostrar la salida del programa
            salida.append("=== SALIDA DEL PROGRAMA ===\n");
            if (resultado != null && !resultado.trim().isEmpty()) {
                salida.append(resultado);
            } else {
                salida.append("(Sin salida)\n");
            }

            // Información adicional de depuración
            salida.append("\n=== INFORMACIÓN ADICIONAL ===\n");
            salida.append(traductor.getDebugInfo());

            return salida.toString();

        } catch (Exception e) {
            // Formatear mensaje de error con detalles
            return "=== ERROR DE EJECUCIÓN ===\n\n" +
                    "Error: " + e.getMessage() + "\n\n" +
                    "Detalles del error:\n" +
                    getStackTraceAsString(e);
        }
    }

    /**
     * Convierte el stack trace de una excepción en una cadena de texto.
     *
     * @param e Excepción de la cual obtener el stack trace
     * @return String con el stack trace completo
     */
    private String getStackTraceAsString(Exception e) {
        java.io.StringWriter sw = new java.io.StringWriter();
        java.io.PrintWriter pw = new java.io.PrintWriter(sw);
        e.printStackTrace(pw); // Escribir stack trace al StringWriter
        return sw.toString();
    }

    /**
     * Guarda el contenido del área de resultados en un archivo de texto.
     * Permite al usuario seleccionar la ubicación y nombre del archivo.
     */
    private void guardarResultado() {
        String resultado = areaResultado.getText();

        // Verificar que haya contenido para guardar
        if (resultado.isEmpty()) {
            mostrarWarning("No hay resultado para guardar");
            return;
        }

        // Configurar selector de archivos para guardar
        JFileChooser guardarEleccion = new JFileChooser();
        guardarEleccion.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));

        int resultado_seleccionado = guardarEleccion.showSaveDialog(this);
        if (resultado_seleccionado == JFileChooser.APPROVE_OPTION) {
            File archivo = guardarEleccion.getSelectedFile();

            // Asegurar que el archivo tenga extensión .txt
            if (!archivo.getName().endsWith(".txt")) {
                archivo = new File(archivo.getPath() + ".txt");
            }

            try {
                // Escribir contenido al archivo
                Files.write(Paths.get(archivo.getPath()), resultado.getBytes());
                actualizarEstado("Resultado guardado: " + archivo.getName());
                mostraInfo(); // Mostrar mensaje de confirmación

            } catch (IOException ex) {
                mostarError("Error al guardar el archivo: " + ex.getMessage());
            }
        }
    }

    /**
     * Limpia completamente ambas áreas de texto (código y resultado).
     * Solicita confirmación si hay cambios sin guardar.
     */
    private void limpiarTodo() {
        // Verificar cambios sin guardar
        if (esModificado && !confirmarDescarte()) {
            return;
        }

        // Limpiar ambas áreas
        areaCodigo.setText("");
        areaResultado.setText("");

        // Actualizar estado
        setEsModificado(false);
        actualizarEstado("Áreas limpiadas");
    }

    /**
     * Muestra un mensaje de bienvenida con código de ejemplo al iniciar la aplicación.
     * Carga automáticamente un ejemplo que demuestra las características del lenguaje Ru.
     */
    private void mostarBienvenida() {
        // Código de ejemplo que muestra las principales características de Ru
        String ejemplo = "# Ejemplo de código Ru\n" +
                "# Asignación de variables\n" +
                "x = 10;\n" +
                "y = 3.14;\n" +
                "nombre = \"Juan\";\n\n" +
                "# Operaciones aritméticas\n" +
                "resultado = x + y;\n" +
                "imprime resultado;\n\n" +
                "# Condicionales\n" +
                "if (x > 5) {\n" +
                "    log \"x es mayor que 5\";\n" +
                "} else {\n" +
                "    log \"x es menor o igual a 5\";\n" +
                "}\n\n" +
                "# Bucles\n" +
                "contador = 0;\n" +
                "while (contador < 3) {\n" +
                "    imprime contador;\n" +
                "    contador = contador + 1;\n" +
                "}";

        // Cargar el ejemplo en el editor
        areaCodigo.setText(ejemplo);
        setEsModificado(false); // No marcar como modificado
        actualizarEstado("Bienvenido al traductor de Ru - Ejemplo cargado");
    }

    /**
     * Muestra un diálogo con varios ejemplos de código predefinidos
     * que el usuario puede seleccionar y cargar en el editor.
     */
    private void mostarEjemplos() {
        // Lista de ejemplos disponibles
        String[] ejemplos = {
                "Ejemplo 1: Variables básicas",
                "Ejemplo 2: Condicionales",
                "Ejemplo 3: Bucles",
                "Ejemplo 4: Operaciones lógicas",
                "Ejemplo 5: Cadenas de texto"
        };

        // Mostrar diálogo de selección
        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Selecciona un ejemplo para cargar:",
                "Ejemplos de Código Ru",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ejemplos,
                ejemplos[0] // Opción por defecto
        );

        // Cargar el ejemplo seleccionado
        if (seleccion != null) {
            CargarEjemplo(seleccion);
        }
    }

    /**
     * Carga un ejemplo específico de código basado en la selección del usuario.
     *
     * @param exampleName Nombre del ejemplo a cargar
     */
    private void CargarEjemplo(String exampleName) {
        String codigo = "";

        // ========== SELECCIONAR CÓDIGO SEGÚN EL EJEMPLO ==========
        switch (exampleName) {
            case "Ejemplo 1: Variables básicas":
                codigo = "# Variables y operaciones básicas\n" +
                        "entero = 42;\n" +
                        "decimal = 3.14159;\n" +
                        "texto = \"Hola Mundo\";\n" +
                        "booleano = true;\n\n" +
                        "suma = entero + decimal;\n" +
                        "imprime suma;\n" +
                        "log texto;";
                break;

            case "Ejemplo 2: Condicionales":
                codigo = "# Estructuras condicionales\n" +
                        "edad = 20;\n" +
                        "nombre = \"Ana\";\n\n" +
                        "if (edad >= 18) {\n" +
                        "    log \"Mayor de edad\";\n" +
                        "    if (edad >= 65) {\n" +
                        "        log \"Tercera edad\";\n" +
                        "    } else {\n" +
                        "        log \"Adulto\";\n" +
                        "    }\n" +
                        "} else {\n" +
                        "    log \"Menor de edad\";\n" +
                        "}";
                break;

            case "Ejemplo 3: Bucles":
                codigo = "# Bucle while\n" +
                        "i = 1;\n" +
                        "suma = 0;\n\n" +
                        "while (i <= 10) {\n" +
                        "    suma = suma + i;\n" +
                        "    log i;\n" +
                        "    i = i + 1;\n" +
                        "}\n\n" +
                        "imprime \"Suma total:\";\n" +
                        "imprime suma;";
                break;

            case "Ejemplo 4: Operaciones lógicas":
                codigo = "# Operaciones lógicas y relacionales\n" +
                        "a = 10;\n" +
                        "b = 20;\n" +
                        "c = 15;\n\n" +
                        "mayor = a > b;\n" +
                        "entre = (c > a) && (c < b);\n" +
                        "alguno = (a > 15) || (b > 15);\n\n" +
                        "imprime mayor;\n" +
                        "imprime entre;\n" +
                        "imprime alguno;";
                break;

            case "Ejemplo 5: Cadenas de texto":
                codigo = "# Trabajo con cadenas\n" +
                        "saludo = \"Hola\";\n" +
                        "nombre = \"Mundo\";\n" +
                        "vacio = \"\";\n\n" +
                        "log saludo;\n" +
                        "log nombre;\n" +
                        "imprime \"Programa completado\";";
                break;
        }

        // ========== CARGAR EL CÓDIGO SELECCIONADO ==========
        // Verificar si hay cambios sin guardar antes de cargar nuevo ejemplo
        if (esModificado && !confirmarDescarte()) {
            return;
        }

        // Cargar el código del ejemplo seleccionado
        areaCodigo.setText(codigo);
        areaResultado.setText(""); // Limpiar resultados previos
        setEsModificado(false); // Marcar como no modificado
        actualizarEstado("Ejemplo cargado: " + exampleName);
    }

    /**
     * Muestra información detallada sobre la aplicación, sus características
     * y los atajos de teclado disponibles.
     */
    private void mostarAcercaDe() {
        String mensaje = "Traductor del Lenguaje Ru\n\n" +
                "Desarrollado con ANTLR4 y Java Swing\n" +
                "Características:\n" +
                "• Variables con tipos dinámicos\n" +
                "• Operaciones aritméticas, lógicas y relacionales\n" +
                "• Estructuras de control (if/else, while)\n" +
                "• Entrada y salida básica\n\n" +
                "Atajos de teclado:\n" +
                "• Ctrl+N: Nuevo archivo\n" +
                "• Ctrl+O: Abrir archivo\n" +
                "• F5: Ejecutar código\n" +
                "• Ctrl+S: Guardar resultado";

        // Mostrar diálogo informativo
        JOptionPane.showMessageDialog(this, mensaje, "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Actualiza el texto de la barra de estado con un nuevo mensaje.
     *
     * @param mensaje Mensaje a mostrar en la barra de estado
     */
    private void actualizarEstado(String mensaje) {
        etiquetaEstado.setText(mensaje);
    }

    /**
     * Establece el estado de modificación del archivo y actualiza el título de la ventana.
     *
     * @param esModificado true si el archivo ha sido modificado, false en caso contrario
     */
    private void setEsModificado(boolean esModificado) {
        this.esModificado = esModificado;

        // Construir título de la ventana
        String titulo = "Traductor Lenguaje Ru";
        if (archivoActual != null) {
            titulo += " - " + archivoActual.getName();
        }
        if (esModificado) {
            titulo += " *"; // Asterisco indica cambios sin guardar
        }
        setTitle(titulo);
    }

    /**
     * Muestra un diálogo de confirmación para preguntar al usuario
     * si desea descartar los cambios sin guardar.
     *
     * @return true si el usuario confirma descartar cambios, false en caso contrario
     */
    private boolean confirmarDescarte() {
        int resultado = JOptionPane.showConfirmDialog(
                this,
                "Hay cambios sin guardar. ¿Desea continuar?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return resultado == JOptionPane.YES_OPTION;
    }

    /**
     * Muestra un diálogo de error con un mensaje específico.
     *
     * @param message Mensaje de error a mostrar
     */
    private void mostarError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Muestra un diálogo de advertencia con un mensaje específico.
     *
     * @param message Mensaje de advertencia a mostrar
     */
    private void mostrarWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Muestra un diálogo informativo confirmando que una operación fue exitosa.
     */
    private void mostraInfo() {
        JOptionPane.showMessageDialog(this, "Resultado guardado exitosamente", "Información", JOptionPane.INFORMATION_MESSAGE);
    }
}