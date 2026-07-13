public class WordCountVisitor implements Visitor {

    private int totalWords = 0;

    @Override
    public void visit(Paragraph paragraph) {

        String texto = paragraph.getText().trim();

        if (!texto.isEmpty()) {
            totalWords += texto.split("\\s+").length;
        }
    }

    @Override
    public void visit(Image image) {
        // imagens não possuem palavras
    }

    @Override
    public void visit(Table table) {
        // tabelas também não possuem palavras neste exemplo
    }

    public int getTotalWords() {
        return totalWords;
    }
}