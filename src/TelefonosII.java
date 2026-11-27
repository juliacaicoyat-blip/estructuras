import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TelefonosII {
    public static void main(String[] args) {
        Map<String, List<String>> contactos =new HashMap<>();

        List telefonos=new ArrayList<>();
        telefonos.add("111111");
        telefonos.add("22222");
        contactos.put("pepe",telefonos);

        telefonos=new ArrayList<>();
        telefonos.add("333333");
        contactos.put("Maria",telefonos);

        List<String> telefonosPepe= new ArrayList<>();
        telefonosPepe=contactos.get("pepe");

        for (String t:telefonosPepe){
            System.out.println(t);
        }
    }
}
