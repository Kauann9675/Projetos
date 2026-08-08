import java.util.Scanner;

public class estudo4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int mult = 1;
        int resultado = 0;
        boolean mostrar = true;

        while (mostrar) {

            System.out.println("Escolha um número de 1 a 10 para ver a tabuada.");
            int algarismo = teclado.nextInt();

            for (int i = 0; i < 10; i++) {

                resultado = algarismo * mult;
                System.out.println(algarismo + "x" + mult + "= " + resultado);
                mult++;

            }
            System.out.println("Deseja ver outra tabuada?");
            System.out.println("1- Sim");
            System.out.println("2- Não");
            int opcao = teclado.nextInt();

            if (opcao == 2) {
                mostrar = false;
            } else if (opcao == 1) {
                mult = 1;
                mostrar = true;
            } else {

                while (opcao != 1 && opcao != 2) {

                    System.out.println("Opção inválida!");
                    System.out.println("Digite apenas 1 ou 2.");

                    opcao = teclado.nextInt();
                    mult = 1;

                }
                if (opcao == 2) {
                    mostrar = false;
                }
            }
        }
    }
}