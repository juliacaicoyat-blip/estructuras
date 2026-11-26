import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Coches {
    public static void main(String[] args) {
        //Lista y adición de elementos llamados coches.
        Scanner sc=new Scanner(System.in);
        String marca;
        List<String> marcas = new ArrayList<>();
       do {
           marca= sc.nextLine();
           marcas.add(marca);
       }while (!marcas.isEmpty());
        Collections.sort(marcas);
        for (String m:marcas){
            System.out.println(m);

        }

    }
}

