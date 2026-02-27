import java.util.Scanner;

public class extra2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        double[] valores = new double[6];
        double totalCred = 0, totalDeb = 0, total = 0;
        char tipoOp;

        for (int i = 0; i < 6; i++) {
            System.out.println("Digite o valor: ");
            valores[i]= entrada.nextDouble();
            System.out.println("Digite o tipo de operação D-Débito ou C-Crédito:");
            tipoOp= entrada.next().toUpperCase().charAt(0);
            if (tipoOp == 'D') {
                totalDeb += valores[i];

            } else if (tipoOp == 'C') {
                totalCred += valores[i];
            }else{
                System.out.println("Operações inválidas! Digite C ou D");
                i--;
            }
        }
        total= totalCred - totalDeb;

        System.out.println("O total de créditos: "+ totalCred);
        System.out.println("O total de débitos: "+ totalDeb);
        System.out.println("O resultado é "+ total);

    }
}
