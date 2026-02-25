class PlainText implements Text {
    String content;
    PlainText(String content){
         this.content = content;
    }

    @Override
    public String render() {
        return this.content;
    }
}