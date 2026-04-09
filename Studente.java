public class Studnete{
    String nome;
    Integer presenze;

    public Studente(String nome, Integer presenze) {
        this.nome = nome;
        this.presenze = presenze;
    }

    public String toString() {
        return nome + " (Presenze: " + presenze + ")";
    }
}