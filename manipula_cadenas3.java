public class manipula_cadenas3 {
    
    public static void main(String[] args) {
        
        String alumno1, alumno2;

        alumno1="david";
        alumno2="david";

        System.out.println(alumno1.equals(alumno2)); // metodo para comprar si son iguales las dos variables, comparando mayusculas y minusculas

        System.out.println(alumno1.equalsIgnoreCase(alumno2)); // metodo para que ignore las mayusculas y minusculas
    }
}
