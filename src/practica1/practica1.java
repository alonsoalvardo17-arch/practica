package practica1;

/**
 *
 * @author Lab3
 */
import java.util.Scanner;
 
public class practica1 {
public static void main(String[] args) {
        Scanner leeer = new Scanner(System.in);
        float c1,c2,c3,promedio;
        System.out.println("dame 3 numeros");
        c1= leeer.nextFloat();
        c2= leeer.nextFloat();
        c3= leeer.nextFloat();
       promedio=(c1+c2+c3)/3;
        if (promedio>=70){
            System.out.println(promedio);
            System.out.println("felises vacaciones");
        }
        else { 
        System.out.println("nos vemos en comple");
    }}
    /**
     * @param args the command line arguments
     */
   
        // TODO code application logic here
    }



