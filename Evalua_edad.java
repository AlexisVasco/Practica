import java.util.*;

public class Evalua_edad {
    
    public static void main(String[] args) {
        
        Scanner entrada=new Scanner(System.in);

        System.out.println("Introduce tu edad, por favor ");

        int edad=entrada.nextInt();

        /*if (edad>=18) {         metodo ssencillo de if

            System.out.println("Eres mayor de edad");
            
        } else {

            System.out.println("Eres menor de edad1");

        } */

        if (edad<18) {

            System.out.println("eres adolecente ");
            } else if (edad<40) {
            System.out.println("Eres joven");
        } else if (edad<65) {
            System.out.println("Eres mayor");            
        } else {
            System.out.println("Cuidate");
        }


    }
}
