import java.util.Scanner;
public class Estudo3 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int a = 0;
        double saldo = 1000;

        while (a == 0) {
            System.out.println("1- Consultar saldo");
            System.out.println("2- Depositar");
            System.out.println("3- Sacar");
            System.out.println("4- Sair");
            int opcao = teclado.nextInt();
            System.out.println();

            switch (opcao ){
                case 1:
                    System.out.println("O saldo é: "+saldo);
                break;

                case 2:
                    System.out.println("Valor para depositar: ");
                    double deposite = teclado.nextDouble();
                    saldo = saldo + deposite;

                    System.out.println("Valor pós depositar: "+saldo+ " reais.");
                break;

                case 3:
                    System.out.println("Valor para sacar: ");
                    double sac = teclado.nextDouble();

                    if (saldo >= sac){
                        saldo = saldo - sac;
                        System.out.println("Valor pós sacar: "+saldo+ " reais.");
                    }
                    else {
                        System.out.println("Saldo insuficiente");
                    }
                break;

                case 4:
                    a = 1;
                break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}