public class manipula_cadenas {
    

    public static void main(String[] args) {
        
        String nombre="Acetaminofen";

        System.out.println(" Mi nombre es " + nombre);
        
        System.out.println(" Mi nombre tiene " + nombre.length() + " letras "); // este metodo, indica cuantos caracteres o letras, tiene

        System.out.println(" La primera letra de mi nombre es " + nombre.charAt(0));

        int ultima_letra;
         
        ultima_letra=nombre.length(); 

        System.out.println(" La ultima letra es " + nombre.charAt(ultima_letra-1));
    }



}
