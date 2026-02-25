public class Application {
    public static void main(String []args) {
        Text t = new PlainText("I am plain test");
        System.out.println(t.render());
        t = new BoldFormatter(t);
        System.out.println(t.render());
        t = new ItalicFormatter(t);
        System.out.println(t.render());
    }
}