public class EjemploStringMetodos {

    public static void main(String[] args){

        String nombre = "Felix";

        System.out.println("nombre.length() = " + nombre.length());

        System.out.println("nombre.roUpperCase() = " + nombre.toUpperCase());

        System.out.println("nombre.toLowerCase() = " + nombre.toLowerCase());

        System.out.println("nombre.equals(\"Felix\") = " + nombre.equals("Felix"));

        System.out.println("nombre.equals(\"felix\") = " + nombre.equals("felix"));

        System.out.println("nombre.equalsIgnoreCase(\"felix\") = " + nombre.equalsIgnoreCase("elix"));

        System.out.println("nombre.compareTo(\"felix\") = " + nombre.compareTo("Felix"));

        System.out.println("nombre.equals(\"Fernan\") = " + nombre.compareTo("Fernan"));

        System.out.println("nombre.chartAt(0) = " + nombre.charAt(0));

        System.out.println("nombre.chartAt(1) = " + nombre.charAt(1));
        System.out.println("nombre.chartAt(4) = " + nombre.charAt(4));

        System.out.println("nombre.chartAt(nombre.length()-1) = " + nombre.charAt(nombre.length()-1));

        System.out.println("nombre.substring(nombre.length()) = " + nombre.substring(1,4));

        String trabalenguas = "trabalenguas";
        System.out.println("trabalenguas = " + trabalenguas.replace("a",".")); //remplazar target el que va remplazar remplace es el xq reemplazar
        System.out.println("trabalenguas = " + trabalenguas);
        System.out.println("trabalenguas.indexof('a') = " + trabalenguas.indexOf('a')); //
        System.out.println("trabalenguas.lastIndexOf('a') = " + trabalenguas.lastIndexOf('a')); //
        System.out.println("trabalenguas.indexof('z') = " + trabalenguas.indexOf("lenguas")); //
        System.out.println("trabalenguas.contains('z') = " + trabalenguas.contains("lenguas")); //
        System.out.println("trabalenguas.startWith(\"lenguas\") = " + trabalenguas.startsWith("t")); //

        System.out.println("trabalenguas.endsWith(\"lenguas\") = " + trabalenguas.endsWith("s")); //
        System.out.println("  trabalenguas  ");

        System.out.println("  trabalenguas  ".trim()); // quita espacios en blanco

    }
}
