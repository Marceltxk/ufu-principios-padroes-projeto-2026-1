// PROXY

public class DocumentoProxy implements Documento {

    private DocumentoSigiloso documento;
    private boolean autorizado;

    public DocumentoProxy(boolean autorizado) {
        this.autorizado = autorizado;
        this.documento = new DocumentoSigiloso();
    }

    @Override
    public void visualizar() {

        if (autorizado) {
            documento.visualizar();
        } else {
            System.out.println("Acesso negado.");
        }

    }

}