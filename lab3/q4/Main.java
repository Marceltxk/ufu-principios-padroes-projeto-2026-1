// CLIENTE

public class Main {

    public static void main(String[] args) {

        Documento funcionarioComPermissao = new DocumentoProxy(true);

        Documento funcionarioSemPermissao = new DocumentoProxy(false);

        funcionarioComPermissao.visualizar();

        funcionarioSemPermissao.visualizar();

    }

}