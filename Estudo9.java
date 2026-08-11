import java.util.Scanner;

public class Estudo9 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double[] notas = new double[10];

        for (int i = 0; i < notas.length; i++){
            System.out.println("Entre com a "+(i + 1)+"° nota");
            notas[i] = teclado.nextDouble();
        }

        int Aprovados = 0;
        int Reprovados = 0;

        for (int i = 0; i < notas.length; i++){
            if (notas[i] >= 7){
                Aprovados = Aprovados + 1;
            } else if (notas[i] <= 6) {
                Reprovados = Reprovados + 1;
            }
        }
        System.out.println("Aluno Aprovados: "+Aprovados);
        System.out.println("Aluno Reprovados: "+Reprovados);
    }
}