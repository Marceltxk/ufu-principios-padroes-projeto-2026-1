public class Main {

    public static void main(String[] args) {

        Veiculo[] veiculos = {
                new Carro("Preto", "Honda", "Civic"),
                new Bicicleta("Azul"),
                new Onibus(46, 2021)
        };

        Visitor impressao = new ImpressaoVisitor();
        Visitor mensagem = new MensagemVisitor();

        System.out.println("=== IMPRESSÃO DOS DADOS ===");

        for (Veiculo v : veiculos) {
            v.aceitar(impressao);
        }

        System.out.println("\n=== MENSAGENS ===");

        for (Veiculo v : veiculos) {
            v.aceitar(mensagem);
        }
    }
}