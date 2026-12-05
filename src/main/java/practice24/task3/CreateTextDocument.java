package practice24.task3;

public class CreateTextDocument implements ICreateDocument {
    @Override public IDocument CreateNew() { return new TextDocument(); }

    @Override
    public IDocument CreateOpen() {
        TextDocument document = new TextDocument();
        document.open();
        return document.isOpened() ? document : null;
    }
}
