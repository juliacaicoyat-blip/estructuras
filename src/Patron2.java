import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Patron2 {
    public static void main(String[] args) {
        Map<String , List<String>> alumnosPorGrupo=new HashMap<>();
        alumnosPorGrupo.computeIfAbsent("1DAW-A", ->  new ArrayList<>().add("d"));
    }
}
