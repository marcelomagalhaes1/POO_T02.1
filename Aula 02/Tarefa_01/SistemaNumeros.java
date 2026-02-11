import java.util.Scanner;

public class SistemaNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int quantidade = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int soma = 0;
        int numero;
        
        System.out.println("Digite numeros inteiros, positivos ou negativos (para finalizar digite -1): ");
        
        while (true) {
            numero = scanner.nextInt();
            
            if (numero == -1) {
                break;
            }
            
            quantidade++;
            soma += numero;
            
            if (numero > maior) {
                maior = numero;
            }
            
            if (numero < menor) {
                menor = numero;
            }
        }
        
        if (quantidade > 0) {
            double media = (double) soma / quantidade;
            
            System.out.println("\nResultados: ");
            System.out.println("Quantidade de numeros: " + quantidade);
            System.out.println("Maior numero: " + maior);
            System.out.println("Menor numero: " + menor);
            System.out.println("Media: " + media);
        } else {
            System.out.println("Nenhum numero foi digitado!");
        }
        
        scanner.close();
    }
}
