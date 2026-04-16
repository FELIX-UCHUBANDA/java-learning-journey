import java.util.Scanner;

public class DetalleDeFactura {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la factura");

        String nombreFactura = "";
        try {
            nombreFactura = scanner.nextLine();
        }catch (Exception e){

            System.out.println("error debe ingresar letras");
            }

        double realDouble = 0;
        double realDoubleDos = 0;

        try {
            System.out.println("Ingrese el primer valor de la factura");
            realDouble = scanner.nextDouble();

            System.out.println("Ingrese el segundo valor de la factura");
            realDoubleDos = scanner.nextDouble();
        }catch (Exception e){

            System.out.println("error debe ingresar numero float");
            main(args);
            System.exit(0);
        }

        double totalDouble = 0.0d;
        double totalImpuestoDouble = 0.0d;
        double impuestoDouble = 0.0d;
        totalDouble = realDouble+realDoubleDos;
        impuestoDouble = totalDouble*0.19;
        totalImpuestoDouble = totalDouble+impuestoDouble;

        System.out.println("La factura "+ nombreFactura + " tiene un total bruto de: " + totalDouble + " con un impuesto de: \n" + impuestoDouble + " y el monto total despues del impuesto es de " + totalImpuestoDouble);

    }
}
