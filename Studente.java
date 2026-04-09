public class Studente{
    String nome;
    Integer presenze;

    public Studente(String nome, Integer presenze) {
        this.nome = nome;
        this.presenze = presenze;
    }

    public Studente(Stirng key, Integer value) {
        //TODO Auto-generated constructor stub
    }

    public String toString() {
        return nome + " (Presenze: " + presenze + ")";
    }
}