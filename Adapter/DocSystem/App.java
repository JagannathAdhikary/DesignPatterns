import java.util.List;
import java.util.ArrayList;
import thirdparty.WordDocument;

public class App{
    public static void main(String []args) {
        List<Document> allDocs = new ArrayList();
        Document pdfDoc = new PDFDocument("PDF document content");
        Document wordDoc = new WordAdapter(new WordDocument("Word document content"));
        allDocs.add(pdfDoc);
        allDocs.add(wordDoc);
        for(Document doc: allDocs) {
            doc.open();
            System.out.println(doc.read());
            doc.close();
        }
    }
}