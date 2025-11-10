package question;
import java.util.Scanner;

public class AtividadeTwo {
    public static void main(String[] args) {
        //2) Escreva um programa que leia o raio de um círculo e calcule sua área e perímetro.

        Scanner sc = new Scanner(System.in);
        float raio = 0;

        System.out.print("Digite o raio: ");
        raio = sc.nextFloat();

        float area = (float) Math.PI * raio * raio;
        float peri = 2 * (float)  Math.PI * raio;

        System.out.println("Sua Área é: " + area);
        System.out.println("Seu perimetro é: " + peri);

    }
}
