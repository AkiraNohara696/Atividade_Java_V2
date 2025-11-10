package question;

import java.util.Scanner;

public class AtividadeThree {
    public static void main(String[] args) {
        //3) Crie um programa que leia a base e a altura de um triângulo e calcule sua área.

        Scanner sc = new Scanner(System.in);
        float altura = 0;
        float base = 0;

        System.out.println("Digite a altura do seu Triângulo: ");
        altura = sc.nextFloat();
        System.out.println("Digite a base do seu Triângulo: ");
        base = sc.nextFloat();

        float area = (base* altura) / 2;

        System.out.println("A area do seu triângulo é: " + area);
    }
}
