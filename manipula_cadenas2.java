public class manipula_cadenas2 {
    

    public static void main(String[] args) {
        
        String frase="hoy es un buen dia para aprender a programar en java ";

        String frase_resumen=frase.substring(0, 24) + "ir a Qutan" + " y " + frase.substring(25, 52);

        System.out.println(frase_resumen);


    }
}
