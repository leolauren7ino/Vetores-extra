import java.util.Scanner;

public class extra1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[6];
        int numPar = 0, par = 0;
        int numImpar = 0, impar = 0;


        for (int i = 0; i < 6; i++) {
            System.out.println("Digite o " + (i + 1) + " número: ");
            numeros[i] = entrada.nextInt();

            if (numeros[i] % 2 == 0) {
                System.out.println("Seu número é par!");
                par = i;
                numPar++;


            } else if (numeros[i] % 2 == 1) {
                System.out.println("Seu número é ímpar!");
                impar = i;
                numImpar++;

            }
        }
        System.out.println("Quantidade de números pares: " + numPar);
        System.out.println("Quantidade de números ímpares: " + numImpar);
    }
}
