import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GestionePresenze{
    
        //metodo
        public void registriPresenze(String nomeStudente){
            if (registro.containsKey(nomeStudente)){
                Integer presenze = registro.get(nomeStudente);
                presenze++;
                registro.put(nomeStudente, presenze);
            else {
                registro.put(nomeStudente, 1);
            }
            }
        }
        public ArrayList<Studente> generaElenco(){
            ArrayList<Studente> elenco = new ArrayList<>();
            for (Map.Entry<Stirng, Integer> entry : registro.entrySet()){
                Studente s = new Studente(entry.getKey(), entry.getValue());
                elenco.add(s);
            }
            return elenco;
        }

    

    }
}