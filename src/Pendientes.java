import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Pendientes {
    public static void main(String[] args) {
        Map<Integer,Integer>num=new HashMap<>();
        int counter=0;
        int[]pendientes={4,6,8,4,6};
        System.out.println(parejaDePendientes(pendientes));
        for (int i = 0; i < pendientes.length; i++) {
            num.put(pendientes[i],num.getOrDefault(pendientes[i],0)+1 );

        }
        for (Integer value:num.values()){
            counter+=value/2;
        }
        System.out.println(counter);

    }
    public static String parejaDePendientes(int[]pendientes){
        int counter=0;
        for (Integer value:num.values()){
            counter+=value/2;
        }

        return String.valueOf(counter);
    }
}
