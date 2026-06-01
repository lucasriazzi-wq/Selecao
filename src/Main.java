
public class Main {

    public static void main(String[] args) {

        Jogador endrick = new Jogador("Endrick", "Atacante", 9);
        Jogador vinicius = new Jogador("Vinicius Jr", "Atacante", 7);
        Jogador alisson = new Jogador("Alisson", "Goleiro", 1);

        endrick.marcarGol();
        endrick.marcarGol();

        vinicius.marcarGol();

        Selecao brasil = new Selecao("Brasil", "Carlo Ancelotti");

        brasil.adicionarJogador(endrick);
        brasil.adicionarJogador(vinicius);
        brasil.adicionarJogador(alisson);

        brasil.exibirEscalacao();
    }
}
