

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

            double nota;

            System.out.println("Insira sua nota : ");
                nota = entrada.nextDouble();

            if(nota >= 7){

                System.out.println("Aprovado!");            }
            else if(nota >= 5 && nota < 7 ){

                System.out.println("Recuperacao!");


            }
            else{

                System.out.println("Reprovado!");
            }
       

        entrada.close();
    }
}