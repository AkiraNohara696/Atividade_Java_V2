package question;

import java.util.Scanner;

public class AtividadeTen {
    public static void main(String[] args) {

        //10) Crie um programa que leia o
        // salário de um funcionário e calcule o novo salário com um aumento de 15%.

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu salario: ");
        float salario = sc.nextFloat();

        float aumento = (salario * 15) / 100;
        salario += aumento;

        System.out.println("Seu novo salario é: " + salario);


    }
}
