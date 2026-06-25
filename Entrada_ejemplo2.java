import javax.swing.*;

public class Entrada_ejemplo2 {
    
    public static void main(String[] args) {
        

        String nombre_usuario=JOptionPane.showInputDialog("Introduce tu nombre, por favor ");

        String edad=JOptionPane.showInputDialog("Introduce tu edad, por favor");

        int edad_usuario=Integer.parseInt(edad);

        System.out.println("Tu nombre es: " + nombre_usuario + " el año que vienes tendras: " + (edad_usuario+1));

        
    }
}
