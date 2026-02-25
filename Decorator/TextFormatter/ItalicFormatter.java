public class ItalicFormatter extends TextDecorator {
    ItalicFormatter(Text text) {
        super(text);
    } 

    @Override
    public String render() {
        return "<i>"+text.render()+"</i>";
    }
}