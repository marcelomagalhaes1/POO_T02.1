public class Teste {
    public static void main(String[] args) {
        try {
            DNA dna1 = new DNA("GAGCCTACTAACGGGAT");
            DNA dna2 = new DNA("CATCGTAATGACGGCCT");

            CalculadoraHamming calculadora = new CalculadoraHamming();

            System.out.println("=== COMPARACAO DE CADEIAS DE DNA ===\n");
            
            calculadora.exibirComparacao(dna1, dna2);
            
            int distancia = calculadora.calcularDistancia(dna1, dna2);
            
            System.out.println("\nDistancia de Hamming: " + distancia);
            System.out.println("\nOcorreram " + distancia + " erros no DNA.");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
