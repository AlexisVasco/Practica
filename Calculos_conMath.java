public class Calculos_conMath {
    public static void main(String[] args) {
        
        //double raiz=Math.sqrt(9);  devuelve valor double, no puede ser int

        double num1=5.85; // se puede usar float, pero finalizando en F

        int resultado=(int)Math.round(num1);  // el metodo round devuelve un long, que no debe de ir en int, para transformar, debe ir asi (int)

        System.out.println(resultado);


    }
}
