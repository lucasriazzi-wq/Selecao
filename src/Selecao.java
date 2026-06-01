
import java.util.ArrayList;

public class Selecao {

    private String pais;
    private String tecnico;
    private ArrayList<Jogador> jogadores;

    public Selecao() {
        jogadores = new ArrayList<>();
    }

    public Selecao(String pais, String tecnico) {
        this.pais = pais;
        this.tecnico = tecnico;
        jogadores = new ArrayList<>();
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void exibirEscalacao() {
        System.out.println("Seleção: " + pais);
        System.out.println("Técnico: " + tecnico);
        System.out.println();

        for (Jogador jogador : jogadores) {
            System.out.println(jogador);
            System.out.println();
        }
    }
}
