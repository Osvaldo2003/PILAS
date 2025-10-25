package com.example.editor.commands;

import com.example.command.Command;
import com.example.editor.Editor;

public class InsertCommand implements Command {

    private final Editor editor;
    private final String text;

    public InsertCommand(Editor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void execute() {
        editor.appendText(text);
    }

    @Override
    public void undo() {
        editor.removeText(text.length());
    }
}
