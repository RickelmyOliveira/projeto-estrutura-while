import java.util.Scanner;

public class menuOpcoesWhile {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        int escolha;
        do {
            System.out.println("Escolha uma opção");
            System.out.println("continuar(1)");
            System.out.println("sair(2)");

            escolha = sc.nextInt();

            sc.nextLine();

            if(escolha == 1 ){

                System.out.println("Digite um franse: ");
                String palavra = sc.nextLine();
                System.out.println(palavra);
            }

        } while (escolha != 2);

            System.out.println("Você saiu");








    }
}
