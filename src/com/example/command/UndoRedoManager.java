package com.example.command;

import com.example.stacks.DynamicStack;

public class UndoRedoManager {

    private final DynamicStack<Command> undoStack = new DynamicStack<>();
    private final DynamicStack<Command> redoStack = new DynamicStack<>();

    // ¡Tu Editor llama a "execute(...)", así debe llamarse este método!
    public void execute(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear(); // limpiar pila de redo al hacer nueva acción
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nada que deshacer.");
            return;
        }
        Command c = undoStack.pop();
        c.undo();
        redoStack.push(c);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nada que rehacer.");
            return;
        }
        Command c = redoStack.pop();
        c.execute();
        undoStack.push(c);
    }
}
