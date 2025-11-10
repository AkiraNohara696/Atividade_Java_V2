package question;

import java.util.Scanner;

public class AtividadeFour {
    public static void main(String[] args) {
        //4) Faça um programa que receba três notas de um aluno (cada nota de 0 a 10) e
        // calcule a média ponderada considerando pesos 2, 3 e 5 para as notas,
        // respectivamente.

        Scanner sc = new Scanner(System.in);

            System.out.println("Digite sua 1° nota: ");
            float nota1 = sc.nextFloat();

            System.out.println("Digite sua 2° nota: ");
            float nota2 = sc.nextFloat();

            System.out.println("Digite sua 3° nota: ");
            float nota3 = sc.nextFloat();

            int peso1 = 2;
            int peso2 = 3;
            int peso3 = 5;

            float media = ((nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / 10);

            System.out.print("A media ponderada das suas notas é: " + media);
            System.out.println();




    }
}
