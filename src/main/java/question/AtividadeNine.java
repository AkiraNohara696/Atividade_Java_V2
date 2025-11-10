package question;

import java.util.Scanner;

public class AtividadeNine {
    public static void main(String[] args) {
        //9) Escreva um programa que leia a idade de
        // uma pessoa em anos, meses e dias, e calcule quantos dias de vida ela tem.

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite quantos anos você tem: ");
        int anos = sc.nextInt();

        System.out.print("Digite quantos meses você tem: ");
        int meses = sc.nextInt();

        System.out.print("Digite quantos dias vocês tem: ");
        int dias = sc.nextInt();

        int totalDias = anos * 365 + meses * 30 + dias;

        System.out.println("Você tem aproximadamente " + totalDias + " dias.");


    }
}
