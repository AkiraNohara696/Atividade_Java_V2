package question;

import java.util.Scanner;

public class AtividadeSix {
    public static void main(String[] args) {
        //6) Escreva um programa que leia dois números inteiros e troque
        // os seus valores, ou seja, o primeiro deve ficar com o valor
        // do segundo e vice-versa.

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int n1 = sc.nextInt();

        System.out.println("Digite o segundo número: ");
        int n2 = sc.nextInt();

        int temp = n1;
         n1 = n2;
         n2 = temp;

        System.out.println("O números foram invertidos, agora N1 é: " + n1 + " E o N2 é: " + n2 );

    }
}
