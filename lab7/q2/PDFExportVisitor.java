public class PDFExportVisitor implements Visitor {

    @Override
    public void visit(Paragraph paragraph) {
        System.out.println("PDF -> Parágrafo: " + paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        System.out.println("PDF -> Imagem: " + image.getFileName());
    }

    @Override
    public void visit(Table table) {
        System.out.println("PDF -> Tabela: "
                + table.getRows()
                + " linhas x "
                + table.getColumns()
                + " colunas");
    }
}