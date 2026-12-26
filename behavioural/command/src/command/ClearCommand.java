package command;

import editor.Editor;

public class ClearCommand extends Command {

    public ClearCommand(Editor editor) {
        super(editor);
    }

    @Override
    public boolean execute() {
        backup();
        editor.textArea.setText("");
        return true;
    }
}
