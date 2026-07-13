public class Main {

    public static void main(String[] args) {

        DocumentElement[] documento = {

                new Paragraph("Visitor é um padrão comportamental."),
                new Image("diagrama.png"),
                new Table(2, 3),
                new Paragraph("Ele permite adicionar novas operações sem modificar as classes existentes.")

        };

        System.out.println("======= EXPORTAÇÃO HTML =======");

        Visitor html = new HTMLExportVisitor();

        for (DocumentElement elemento : documento) {
            elemento.accept(html);
        }

        System.out.println("\n======= EXPORTAÇÃO PDF =======");

        Visitor pdf = new PDFExportVisitor();

        for (DocumentElement elemento : documento) {
            elemento.accept(pdf);
        }

        System.out.println("\n======= CONTAGEM DE PALAVRAS =======");

        WordCountVisitor contador = new WordCountVisitor();

        for (DocumentElement elemento : documento) {
            elemento.accept(contador);
        }

        System.out.println("Total de palavras: " + contador.getTotalWords());

    }
}