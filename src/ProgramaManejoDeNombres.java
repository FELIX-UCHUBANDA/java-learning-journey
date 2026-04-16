import java.util.Scanner;

public class ProgramaManejoDeNombres {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        String[] nombres = new String[3];

        for (int i=0;i<3;i++){
            System.out.printf("Ingrese el nombre " + (i+1) + ": ");
            nombres[i]= scanner.nextLine();
        }

        String nombre1 = nombres[0];
        String nombre2 = nombres[1];
        String nombre3 = nombres[2];

        String resultado1 = String.valueOf(nombre1.charAt(1)).toUpperCase();
        String resultadou1 = nombre1.substring(nombre1.length()-2);
        String resultado2 = String.valueOf(nombre2.charAt(1)).toUpperCase();
        String resultadou2 = nombre2.substring(nombre2.length()-2);
        String resultado3 = String.valueOf(nombre3.charAt(1)).toUpperCase();
        String resultadou3 = nombre3.substring(nombre3.length()-2);
        System.out.println("\nresultado = " + resultado1+"."+resultadou1+"_"+resultado2+"."+resultadou2+"_"+resultado3+"."+resultadou3);


    }
}
