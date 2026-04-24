import java.util.Scanner;

public class tabuadaWhile {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número positivo, e irei calcular a tabuada do mesmo: ");
        int numero = sc.nextInt();


        System.out.println("A tabuada do "+numero+" é: ");

        estruturaWhile(numero);
    }

    public static void estruturaWhile(int numero){
        int resultado = 0;

        while (true){
            for (int i = 0; i <=10 ; i++){
                resultado = numero * i;
                System.out.println(numero+" x "+i+ " = "+resultado);
            }
            break;
        }
    }

}
