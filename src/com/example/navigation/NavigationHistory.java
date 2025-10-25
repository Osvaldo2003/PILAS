package com.example.navigation;

import com.example.stacks.DynamicStack;

public class NavigationHistory {

    private final DynamicStack<String> backStack = new DynamicStack<>();
    private final DynamicStack<String> forwardStack = new DynamicStack<>();
    private String currentPage;

    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        forwardStack.clear(); // HU-03: se limpia la pila de adelante
        System.out.println("Visitando: " + url);
    }

    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("No hay páginas anteriores.");
            return;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        System.out.println("Retrocediendo a: " + currentPage);
    }

    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("No hay páginas siguientes.");
            return;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        System.out.println("Avanzando a: " + currentPage);
    }

    public String getCurrentPage() {
        return currentPage;
    }
}
