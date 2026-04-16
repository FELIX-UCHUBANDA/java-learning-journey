public class EjemploStringValidar {

    public static void main(String[] args) {

        String curso = null;

        boolean esNulo = curso == null;

        System.out.println("esNulo = " + esNulo);

        if (esNulo) {
            curso = "Progamacion Java";
        }
        boolean esVacio = curso.length() == 0;

        System.out.println("esVacio = " + esVacio);

        boolean esVacio2 = curso.length() == 0;

        System.out.println("esVacio2 = " + esVacio2);

        boolean esBlaco = curso.isBlank();

        System.out.println("esBlanco = " + esBlaco);

        if (esBlaco == false){
            System.out.println(curso.toUpperCase());
            System.out.println("bienvenido al curso ".concat(curso));
        }

    }
}
