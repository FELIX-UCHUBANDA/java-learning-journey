public class PrimitivosFloat {
    public static void main(String[] args){

        float realFloat = 1.5e4f;
        System.out.println("realFloat = " + realFloat);
        System.out.println(" un real flotante en byte = " + Float.BYTES);
        System.out.println(" un real flotante en bytes = " + Float.SIZE);
        System.out.println(" MAXIMO VALOR PARA FLOAT = " + Float.MAX_VALUE);
        System.out.println(" minimo valor para float = " + Float.MIN_VALUE);

        double realDouble = 3.4028235E38;
        System.out.println(" realDouble = " + realDouble);

        System.out.println(" un double corresponde en byte a = " + Double.BYTES);
        System.out.println(" un double corresponde en bytes = a " + Double.SIZE);
        System.out.println(" MAXIMO VALOR PARA double = " + Double.MAX_VALUE);
        System.out.println(" minimo valor para double = " + Double.MIN_VALUE);

    }

}
