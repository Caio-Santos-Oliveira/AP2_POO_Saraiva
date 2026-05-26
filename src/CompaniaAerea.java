import java.util.ArrayList;

public class CompaniaAerea {
    public String nome;
    public String descricao;
    public ArrayList<Aviao> avioes = new ArrayList<>();

    public CompaniaAerea() {
    }

    public CompaniaAerea(String nome, String descricao, ArrayList<Aviao> avioes) {
        this.nome = nome;
        this.descricao = descricao;
        this.avioes = avioes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ArrayList<Aviao> getAvioes() {
        return avioes;
    }

    public void setAvioes(ArrayList<Aviao> avioes) {
        this.avioes = avioes;
    }

    @Override
    public String toString() {
        return "COMPANIA AÉREA-" +
                "Nome: " + nome + '\'' +
                ", Descricao: " + descricao + '\'' +
                ", Aviões: " + avioes;
    }
}
