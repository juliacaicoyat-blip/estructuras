import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Alturas {
    static List<Double>alturas=new ArrayList<>();
    static double media;
    public static void main(String[] args) {

        int numAlumnos=numeroAlumnos();

    }
    public static int numeroAlumnos(){
        System.out.println("int el num");
        Scanner sc=new Scanner(System.in);
        return sc.nextInt();

    }
    public static void  leerAlturas(int cuantas){
        System.out.println("altas");
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < cuantas; i++) {
            alturas.add(sc.nextDouble());



        }



    }
    public static Double calculaMedia(){
        double suma=0;
        for (Double d :alturas){
            suma+=d;

        }
        return media/suma;

    }
    public static int calcularAlumnosAlturaSuperior(double media){
        return media;

    }
    public static int calcularAlumnosAlturaInferior(double media){
        return media;
    }



}
