public class FatorialIterativo {
    private long contador;
    private long numero;

    public static void CalculcularFI(long numero) {
        for (long contador = numero - 1; contador >= 1; contador--){
            numero = numero * contador;

        }

        System.out.println("Resultado: "+ numero);
    }
}
