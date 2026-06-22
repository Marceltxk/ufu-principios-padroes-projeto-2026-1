public class Cinemateca {

    private Amplificador amplificador;
    private Luzes luzes;
    private Pipoqueira pipoqueira;
    private Projetor projetor;
    private Player player;
    private Telao telao;

    public Cinemateca() {
        this.amplificador = new Amplificador();
        this.luzes = new Luzes();
        this.pipoqueira = new Pipoqueira();
        this.projetor = new Projetor();
        this.player = new Player();
        this.telao = new Telao();
    }

    public void ritualDomingo(String filme) {
        System.out.println("=== Iniciando ritual de domingo ===");

        pipoqueira.liga();
        pipoqueira.rebenta();
        luzes.desliga();
        telao.abaixa();
        projetor.liga();
        amplificador.liga();
        amplificador.volume(10);
        player.liga();
        player.play(filme);
    }

    public void fimDoFilme() {
        System.out.println("\n=== Encerrando sessão ===");

        player.desliga();
        amplificador.desliga();
        projetor.desliga();
        telao.sobe();
        luzes.liga();
        pipoqueira.desliga();
    }
}