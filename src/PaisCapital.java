import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PaisCapital {
    public static void main(String[] args) {
        Map<String,String> paises=new HashMap<>();
        paises.put("España","Madrid");
        paises.put("Francia","Paris");
        Scanner sc=new Scanner(System.in);
        System.out.println("int pais");
        String pais= sc.nextLine();
        System.out.println(paises.get(pais));
        System.out.println();


    }
}
