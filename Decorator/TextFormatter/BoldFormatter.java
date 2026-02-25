class BoldFormatter extends TextDecorator {

    BoldFormatter(Text text){
        super(text);
    }

    @Override
    public String render() {
        return "<b>"+text.render()+"</b>";
    }
}