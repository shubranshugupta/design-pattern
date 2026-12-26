package command;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import editor.Editor;

public class ReplaceCommand extends Command {
    private String word;
    private String replacement;

    public ReplaceCommand(Editor editor, String word, String replacement) {
        super(editor);
        this.word = word;
        this.replacement = replacement;
    }

    @Override
    public boolean execute() {
        backup();
        editor.textArea.setText(editor.textArea.getText()
                .replaceAll("(?<!\\S)" + Pattern.quote(word) + "(?!\\S)", Matcher.quoteReplacement(replacement)));
        return true;
    }
}
