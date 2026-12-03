import java.io.*;
import java.util.*;

public class Anagramas {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("/IdeaProjects/estructuras/resources/fichero"));
        String line;
        String palabra;
        String anagrama;
        String res="";
        while ((line = reader.readLine())!=null) {
            //Trabajar con line
            anagrama=alphabetize(palabra);
            ArrayList<String>l=anagramas.getOrDefault(anagrama,new ArrayList<>());
            l.add(palabra);
            anagramas.put(anagrama,l);
        }
        reader.close();
        for (List<String>l:anagramas.values()){
            if(l.size()>=minGroupSize){
                res +=l.size()+":"+l.toString()+"\n";

            }

        }

    }
    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }

}
