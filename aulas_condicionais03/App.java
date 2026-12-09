

import java.util.Scanner;

public class App {

    public static void main(String[]args){

        Scanner entrada = new Scanner(System.in);

        double saldo;
        double saque;
        
        System.out.println("Digite seu saldo: ");

        saldo = entrada.nextDouble();

        System.out.println("Seu saldo: ");
        System.out.println(saldo);

        System.out.println("Quanto deseja sacar? ");
        saque = entrada.nextDouble();
        if(saque <= 0){

            System.out.println("Valor de saque invalido!");
        }
        else if(saque > saldo){

            System.out.println("Saldo insuficiente!");

        }else{
            System.out.println("Saque realizado!");
            saldo = saldo - saque;

            System.out.println("Saldo final: ");
            System.out.println(saldo);


        }

        entrada.close();
    }
    
}
