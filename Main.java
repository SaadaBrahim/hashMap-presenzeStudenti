    import java.util.ArrayList;
    import java.util.HashMap;
    import java.util.Map;   
    public class Main{
    public static void main(String[] args){
    HashMap<String, Integer> registro = new HashMap<>();
    registro.put("Mauro Rossi", 0);
        registro.put("Anna Bianchi", 0);

        registraPresenza(registro, "Mauro Rossi");
        registraPresenza(registro, "Mauro Rossi");
        registraPresenza(registro, "Paolo Verdi"); 


        System.out.println("Registro finale: " + registro);
    }

    public static void registraPresenza(HashMap<String, Integer> reg, String nome) {
        if (reg.containsKey(nome)) {
            Integer attuali = reg.get(nome);
            reg.put(nome, attuali + 1);
            System.out.println("Presenza aggiunta a: " + nome);
        } else {
            System.out.println("Errore: " + nome + " non è nel registro.");
        }
    }
}
    
    