import java.util.HashMap;
import java.util.Map;

public class Patron1 {
    public static void main(String[] args) {
        String texto="el perro y el gato y el ratón";
        Map<String ,Integer >frequencias=new HashMap<>();
        String []palabras=texto.split("");
        for (String palabra:palabras){
            frequencias.put(palabra, frequencias.getOrDefault(palabra,0+1));

        }
        System.out.println(frequencias);
    }
}
