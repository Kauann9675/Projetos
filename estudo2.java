import java.util.Scanner;

public class estudo2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Escolha o 1° número :");
        double numero1= teclado.nextDouble();

        System.out.print("Escolha o 2° número :");
        double numero2= teclado.nextDouble();

        double soma = numero1 + numero2;
        double subtracao = numero1 - numero2;
        double multiplicacao = numero1 * numero2;
        double divisao = numero1 / numero2;

        System.out.println("Qual operação deseja realizar (escolha um número): 1-Soma 2-Subtração 3-Multiplicação 4-Divisão");
        int operacao = teclado.nextInt();

        if (operacao == 1) {
            System.out.println(+soma);
        }
        if (operacao == 2) {
            System.out.println(+subtracao);
        }
        if (operacao == 3) {
            System.out.println(+multiplicacao);
        }
        if (operacao == 4) {
            System.out.println(+divisao);
        }
    }
}