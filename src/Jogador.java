
public class Jogador {

    private String nome;
    private int numero;
    private int golsMarcados;
    private String posicao;

    public Jogador() {
    }

    public Jogador(String nome, String posicao, int numero) {
        this.nome = nome;
        this.posicao = posicao;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void marcarGol() {
        golsMarcados++;
    }

    @Override
    public String toString() {
        return "Nome: " + nome
                + "\nPosição: " + posicao
                + "\nCamisa: " + numero
                + "\nGols: " + golsMarcados;
    }
}
