import java.util.Scanner;
public class Retangulo {
    public void criarRetangulo(Scanner teclado){
        System.out.println("Digite a largura do retângulo:");
        int largura = teclado.nextInt();
        System.out.println("Digite a altura do retângulo:");
        int altura = teclado.nextInt();
        for (int i = 0; i < largura; i++) {
            System.out.print("* ");
        }
        for (int i = 0; i < altura - 2; i++) {
            System.out.print("\n* ");
            for (int j = 0; j < largura - 2; j++) {
                System.out.print("  ");
            }
            System.out.print("*");
        }
        System.out.println();
        for (int i = 0; i < largura; i++) {
        System.out.print("* ");
        }
        System.out.println();
        System.out.println();
    }
    
}
