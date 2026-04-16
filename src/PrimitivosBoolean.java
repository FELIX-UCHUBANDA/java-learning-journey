public class PrimitivosBoolean {

    public static void main(String[] args){

        boolean datoLogico = Boolean.FALSE;
        System.out.println("datoLogico = " + datoLogico);

        double d = 98765.43e-3;
        float f = 12345e3f;

        datoLogico = d>f;
        System.out.println("f = " + f);

        datoLogico = d<f;
        System.out.println("datoLogico = " + datoLogico);

        boolean esIgual = (3-2==1);
        System.out.println("esIgual = " + esIgual);
    }
}
