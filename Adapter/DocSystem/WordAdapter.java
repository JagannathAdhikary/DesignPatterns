import thirdparty.WordDocument;

class WordAdapter implements Document{
    WordDocument wordDocument;
    WordAdapter(WordDocument wordDocument) {
        this.wordDocument = wordDocument;
    }

    @Override
    public void open() {
        this.wordDocument.openDoc();
    }

    @Override
    public String read() {
        return this.wordDocument.getContent();
    }

    @Override
    public void close() {
        this.wordDocument.closeDoc();
    }
}