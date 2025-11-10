package question;

import java.util.Scanner;

public class AtividadeFive {

    public static void main(String[] args) {
        //5) Faça um programa que receba o salário base de um funcionário e
        // calcule o seu salário líquido, considerando que o funcionário
        // recebe 5% de comissão sobre o salário base.

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu salário aqui: ");
        float salario = sc.nextFloat();

        System.out.println();

        float comissao = (salario * 5)/100;
        float total = (salario + comissao);

        System.out.println("Seu salario é: " + salario);
        System.out.println("Sua comissão é: " + comissao);
        System.out.println("O total ficou: " + total);

    }
}
