package com.example.editor.commands;

import com.example.command.Command;
import com.example.editor.Editor;

public class DeleteCommand implements Command {

    private final Editor editor;
    private final int length;
    private String deletedText = "";

    public DeleteCommand(Editor editor, int length) {
        this.editor = editor;
        this.length = length;
    }

    @Override
    public void execute() {
        String text = editor.getText();
        if (length > 0 && length <= text.length()) {
            deletedText = text.substring(text.length() - length);
            editor.removeText(length);
        }
    }

    @Override
    public void undo() {
        editor.appendText(deletedText);
    }
}
