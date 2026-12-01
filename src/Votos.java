import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Votos {
    public static void main(String[] args) {
        List<String>votos=new ArrayList<>(List.of("n","i","z"));
        ganador(votos);
    }
    public static String ganador (List<String >votos){
        String normalizado;
        int maxvotos=0;
        String ganador="";
        Map<String ,Integer> recuentos =new HashMap<>();
        for (String voto:votos){
            normalizado=voto.trim().toLowerCase();
            recuentos.put(normalizado,recuentos.getOrDefault(normalizado,0)+1);
        }
        for (Map.Entry<String,Integer> entry:recuentos.entrySet()){
            if(entry.getValue()>maxvotos){
                maxvotos= entry.getValue();
                ganador=entry.getKey().substring(0,1).toUpperCase()+entry.getKey().substring(0);

            }

        }
        return "";
    }
}
