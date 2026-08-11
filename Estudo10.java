import java.util.Scanner;

    public class Estudo10 {

        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in); {

                int[] numeros = new int[10];

                for (int i = 0; i < numeros.length; i++){

                    System.out.println("Entre com o "+(i + 1)+"° número:");
                    numeros[i] = teclado.nextInt();
                }

                int par = 0;
                int impar = 0;

                for (int i = 0; i < numeros.length; i++){
                    if (numeros[i] % 2 == 0){
                        par++;
                    } else {
                        impar++;
                    }
                }
                System.out.println("Quantidade de pares: "+par);
                System.out.println("Quantidade de ímpares: "+impar);
            }
        }
    }

