public class EjemploStringExtensionArchivo {

    public static void main(String[] args){

        String archivo = "alguna.imagen.jpeg";

        int i = archivo.lastIndexOf("."); //obtiene el primer indice desde el ultimo "." indexOf encuentra al primero
        System.out.println("archivo.length() = " + archivo.length());
        System.out.println("archivo.subString(archivo.lenght()-4) = " + archivo.substring(i+1));//saca del total menos el valor que se le pide

    }
}
