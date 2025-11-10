package question;

import java.util.Scanner;

public class AtividadeSeven {
    public static void main(String[] args) {

        //7) Crie um programa que leia o valor do depósito mensal
        // em uma poupança e a taxa de juros mensal, e calcule o montante após 12 meses.

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do depósito mensal: ");
        double deposito = sc.nextDouble();

        System.out.print("Digite a taxa de juros mensal (em %): ");
        double jurosMensal = sc.nextDouble();

        double taxa = jurosMensal / 100;

        double total = 0;

        for (int i = 0; i < 12; i++) {
            total += deposito;
            total += total * taxa;
        }

        System.out.println("Após 12 meses, o total será: R$" + total);




    }
}
