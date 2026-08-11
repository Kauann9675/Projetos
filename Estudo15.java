import java.util.Scanner;

public class Estudo15 {

    public static double calcularMedia(double n1, double n2){
        return (n1 + n2)/2;
    }

    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Entre com as 1° nota");
        double n1 = teclado.nextDouble();
        System.out.println("Entre com as 2° nota");
        double n2 = teclado.nextDouble();

        double resultado = calcularMedia(n1, n2);
        System.out.println(resultado);

        if (resultado >= 7){
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
