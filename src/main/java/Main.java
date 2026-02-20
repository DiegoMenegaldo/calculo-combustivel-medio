import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        calcular();
    }

    public static void calcular(){
        Scanner quilometros = new Scanner(System.in);
        Scanner litros = new Scanner(System.in);

        double quilometragem;
        double qtdLitros;

        System.out.print("Digite a quantidade de quilômetros que o carro andou: ");
        quilometragem = quilometros.nextDouble();
        System.out.print("Digite a quantidade de litros consumida: ");
        qtdLitros = litros.nextDouble();

        double consumo = quilometragem / qtdLitros;

        System.out.printf("O consumo médio do seu veículo foi de : %.2f", consumo, "Km/l");

    }
}
