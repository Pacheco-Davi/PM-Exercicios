import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int programa;
        do {
            System.out.println("Escolha o programa:");
            System.out.println("0 - Sair");
            System.out.println("1 - Calculadora Simples");
            System.out.println("2 - Desenhar Retângulo");
            System.out.print("Número: ");
            programa = teclado.nextInt();

            switch (programa) {
                case 1:
                    System.out.println("Executando Calculadora Simples...");
                    Calculadora calc = new Calculadora();
                    calc.init();
                    break;
                case 2:
                    Retangulo ret = new Retangulo();
                    ret.criarRetangulo(teclado);
                    break;
                default:
                    System.out.println("Número inválido, tente novamente");
            }
        } while (programa > 1 || programa < 2);
        teclado.close();
    }
}
