package com.example;

import com.example.navigation.NavigationHistory;
import com.example.editor.Editor;

public class Main {
    public static void main(String[] args) {

        // ===== HISTORIAL DE NAVEGACIÓN =====
        System.out.println("=== DEMO HISTORIAL DE NAVEGACIÓN ===");
        NavigationHistory nav = new NavigationHistory();
        nav.visit("google.com");
        nav.visit("openai.com");
        nav.goBack();
        nav.goForward();
        nav.visit("yahoo.com"); // esto limpia la pila de forward

        // ===== EDITOR (usa Undo/Redo internamente) =====
        System.out.println("\n=== DEMO EDITOR DE TEXTO (UNDO/REDO) ===");
        Editor editor = new Editor();            // tu Editor NO recibe parámetros

        editor.insert("Hola ");
        editor.insert("Mundo");
        System.out.println("Texto actual: " + editor.getText()); // Hola Mundo

        editor.undo();
        System.out.println("Después de deshacer: " + editor.getText()); // Hola

        editor.redo();
        System.out.println("Después de rehacer: " + editor.getText()); // Hola Mundo

        editor.delete(2); // borra los últimos 2 caracteres (ejemplo)
        System.out.println("Después de borrar: " + editor.getText());
    }
}
