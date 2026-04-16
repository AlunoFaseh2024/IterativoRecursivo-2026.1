public class FatorialRecursivo {


    public static void CalculcularFR(long numero) {
    long contador;
    contador = numero - 1;

    if (contador <=1){
        System.out.println("Resultado: " + numero);

    } else {
        numero = numero * contador;
        CalculcularFR(numero);
    }

    }
}
