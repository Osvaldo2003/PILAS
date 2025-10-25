package com.example.editor;

import com.example.command.Command;
import com.example.command.UndoRedoManager;
import com.example.editor.commands.InsertCommand;
import com.example.editor.commands.DeleteCommand;

public class Editor {

    private final StringBuilder text = new StringBuilder();
    private final UndoRedoManager manager = new UndoRedoManager();

    public void insert(String str) {
        manager.execute(new InsertCommand(this, str));
    }

    public void delete(int length) {
        manager.execute(new DeleteCommand(this, length));
    }

    public void undo() {
        manager.undo();
    }

    public void redo() {
        manager.redo();
    }

    public void appendText(String str) {
        text.append(str);
    }

    public void removeText(int length) {
        if (length > 0 && length <= text.length()) {
            text.delete(text.length() - length, text.length());
        }
    }

    public String getText() {
        return text.toString();
    }
}
