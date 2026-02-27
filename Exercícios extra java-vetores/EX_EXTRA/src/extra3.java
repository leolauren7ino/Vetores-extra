import java.text.DecimalFormat;
import java.util.Scanner;

public class extra3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        DecimalFormat numFormatado = new DecimalFormat("#,##0.00");

        double[] temperatura = new double[7];
        double somaTemp = 0, media = 0;
        int contTemp = 0;

        for (int i = 0; i < 7; i++) {
            System.out.println("Digite a temperatura do " + (i + 1) + " dia: ");
            temperatura[i] = entrada.nextDouble();
            somaTemp += temperatura[i];

        }
        media = somaTemp / 7;
        for (int i = 0; i < 7; i++){
            if (temperatura[i] > media) {
                contTemp++;

            }
    }
            System.out.println("A média de temperatura da semana foi: "+ numFormatado.format(media));
            System.out.println("A quantidade de dia(s) com temperatura acima da média:"+contTemp);
        }


    }
