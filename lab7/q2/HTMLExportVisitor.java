public class HTMLExportVisitor implements Visitor {

    @Override
    public void visit(Paragraph paragraph) {
        System.out.println("<p>" + paragraph.getText() + "</p>");
    }

    @Override
    public void visit(Image image) {
        System.out.println("<img src=\"" + image.getFileName() + "\">");
    }

    @Override
    public void visit(Table table) {
        System.out.println("<table>");
        for (int i = 0; i < table.getRows(); i++) {
            System.out.println("   <tr>");
            for (int j = 0; j < table.getColumns(); j++) {
                System.out.println("      <td></td>");
            }
            System.out.println("   </tr>");
        }
        System.out.println("</table>");
    }
}