package org.example.ru;

// Importa las clases necesarias para crear interfaces gráficas y para el manejo de logs
import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    // Se crea un logger para registrar eventos, errores u otra información relevante
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // Imprime un mensaje en la consola indicando el inicio del programa
        System.out.println("=== Traductor del Lenguaje Ru ===");

        // Ejecuta el código dentro del hilo de eventos de Swing para asegurar que la GUI funcione correctamente
        SwingUtilities.invokeLater(() -> {
            try {
                // Intenta establecer el "Look and Feel" del sistema operativo actual (apariencia nativa)
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Si ocurre un error al establecer el Look and Feel, se registra con nivel SEVERE
                LOGGER.log(Level.SEVERE, "Error al establecer el LookAndFeel", e);
            }

            // Crea una instancia de la interfaz gráfica TraductorGUI y la hace visible
            new TraductorGUI().setVisible(true);
        });
    }
}
