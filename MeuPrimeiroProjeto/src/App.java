import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String cidade;
        int ano;
        double temperatura;

        System.out.println("Digite o nome da cidade:");
         cidade = entrada.nextLine();

        System.out.println("Digite o ano:");
         ano = entrada.nextInt();

        System.out.println("Digite a temperatura:");
         temperatura = entrada.nextDouble();

        System.out.println(cidade);
        System.out.println(ano);
        System.out.println(temperatura);

        entrada.close();
    }
}