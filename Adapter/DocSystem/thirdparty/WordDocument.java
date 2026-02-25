package thirdparty;

public class WordDocument {
    private String content;
    public WordDocument(String content) {
        this.content = content;
    }

    public void openDoc() {
        System.out.println("Word Document Opened");
    }

    public String getContent() {
        return this.content;
    }

    public void closeDoc() {
        System.out.println("Word Document Closed");
    }
}