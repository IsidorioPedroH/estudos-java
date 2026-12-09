

import java.util.Scanner;

public class App {

    public static void main(String[] args){
Scanner entrada = new Scanner (System.in);

int idade;

System.out.println("Digite sua idade: ");

idade = entrada.nextInt();

if(idade > 0 && idade <= 12 ){

    System.out.println("Crianca!");
}else if(idade >= 13 && idade<= 17){

    System.out.println("Adolescente!");

}else if(idade >= 18 && idade <= 59){

    System.out.println("Adulto!");

}else if(idade >= 60){

    System.out.println("Idoso!");
}else{

        System.out.println("Idade invalida!");
    }

 entrada.close(); 
 
    }
  
}

