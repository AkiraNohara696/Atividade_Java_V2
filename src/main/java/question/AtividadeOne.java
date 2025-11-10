package question;

import java.util.Scanner;

public class AtividadeOne   {
    public static void main(String[] args) {
        //1) Faça um programa que solicite
        // dois números inteiros e exiba a soma, subtração, multiplicação e divisão entre eles.

        Scanner sc = new Scanner(System.in);
        int num1, num2;

        System.out.println("Digite o primeiro numero: ");
        num1 = sc.nextInt();

        System.out.println("Digite o segundo numero: ");
        num2 = sc.nextInt();

        int soma = num1 + num2;
        int sub = num1 - num2;
        int mult = num1 * num2;
        int div = num1 / num2;

        System.out.println("Seu total em Soma: " + soma);
        System.out.println("Seu total em Subtração: " + sub);
        System.out.println("Seu total em Multiplicação: " + mult);
        System.out.println("Seu total em Divisão: " + div);
    }
}
