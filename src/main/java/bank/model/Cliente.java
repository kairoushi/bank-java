package bank.model;

public class Cliente extends Pessoa {
    private int score;

    public Cliente(String nome, String cpfCnpj, int score) {
        super(nome, cpfCnpj);
        this.score = score;
    }

    public Cliente() {
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "score=" + score +
                '}';
    }
}

