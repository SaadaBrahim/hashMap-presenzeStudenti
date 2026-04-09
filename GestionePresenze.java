
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;

public class GestionePresenze {
    
    private Map<String, Integer> registro = new HashMap<>();

    public void registraPresenze(String nomeStudente) {
        if (registro.containsKey(nomeStudente)) {
            Integer presenze = registro.get(nomeStudente);
            presenze++;
            registro.put(nomeStudente, presenze);
        } else {
            registro.put(nomeStudente, 1);
        }
    }

    public ArrayList<Studente> generaElenco() {
        ArrayList<Studente> elenco = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : registro.entrySet()) {
            Studente s = new Studente(entry.getKey(), entry.getValue());
            elenco.add(s);
        }
        return elenco;
    }
}
