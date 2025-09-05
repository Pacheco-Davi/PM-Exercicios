import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Calculadora {
    private List<Integer> numeros = new ArrayList<>();
    private Scanner teclado;
    private int escolha;
    public int init(){
        System.out.println("Escolha a operação: \n1 - Dividir dois números  \n2 - Maior entre três números \n3 - Armazenar números \n4 - Somar números armazenados \n5 - Contar pares e ímpares \n0 - Sair");
        System.out.print("\nNúmero: ");
        do {
            switch (escolha) {
                case 0:
                    System.out.println("Saindo...");
                    break;
                case 1:
                    Dividir(teclado);
                    break;
                case 2:
                    Maior(teclado);
                    break;
                case 3:
                    Armazenar(teclado);
                    break;
                case 4:
                    Somar(numeros);
                    break;
                case 5:
                    ContarParesImpares(numeros);
                    break;
                default:
                    System.out.println("Número inválido, tente novamente");
                    break;
            }
        } while (escolha > 5);
        return 0;
    }
    public void Dividir(Scanner teclado){
        System.out.print("Digite o primeiro número: ");
        double a = teclado.nextDouble();
        System.out.print("Digite o segundo número: ");
        double b = teclado.nextDouble();
        if (b != 0) {
            System.out.println("Resultado: " + (a / b));
        } else {
            System.out.println("Erro: divisão por zero!");
        }
    }
    public void Maior(Scanner teclado){
        System.out.print("Digite o primeiro número: ");
        int n1 = teclado.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = teclado.nextInt();
        System.out.print("Digite o terceiro número: ");
        int n3 = teclado.nextInt();
        int maior = Math.max(n1, Math.max(n2, n3));
        System.out.println("O maior número é: " + maior);
    }
    public List<Integer> Armazenar(Scanner teclado){
        System.out.print("Quantos números deseja armazenar? ");
            int qtd = teclado.nextInt();
            for (int i = 0; i < qtd; i++) {
                System.out.print("Digite o número " + (i + 1) + ": ");
                numeros.add(teclado.nextInt());
            }
        return numeros;
    }
    public void Somar(List<Integer> numeros){
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println("Soma dos números armazenados: " + soma);
    }
    public void ContarParesImpares(List<Integer> numeros){
        int pares = 0, impares = 0;
        for (int num : numeros) {
            if (num % 2 == 0) pares++;
            else impares++;
        }
        System.out.println("Pares: " + pares + " | Ímpares: " + impares);
    }
}
