package question;

import java.util.Scanner;

public class AtividadeEight {
    public static void main(String[] args) {
        //8) Faça um programa que leia
        // um número inteiro e exiba a sua tabuada de multiplicação até o décimo valor.

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número: ");
        int n1 = sc.nextInt();
        System.out.println();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n1 + " X " + i + " = " + (n1*i));
        }
    }
}
