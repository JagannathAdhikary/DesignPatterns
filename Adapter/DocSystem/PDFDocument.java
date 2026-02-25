class PDFDocument implements Document{
    private String content;
    PDFDocument(String content) {
        this.content = content;
    }

    @Override
    public void open() {
        System.out.println("PDF Doc opened");
    }

    @Override
    public String read() {
        return this.content;
    }

    @Override
    public void close() {
        System.out.println("PDF closed");
    }
}