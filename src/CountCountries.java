import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CountCountries {
    public static void main(String[] args) throws IOException {
        BufferedReader reader= new BufferedReader(new FileReader());
        String line;
        String []datos;
        String pais;
        Map<String,Integer> paises=new HashMap<>();
        while (line= reader.readLine()!=null){
            datos=line.split(",");
            pais=datos[6];
            paises.put(pais,paises.getOrDefault(pais,0)+1);
        }
        reader.close();
    }
    public static Map<String,Integer> CountCountries(){
        return "o";

    }
}
