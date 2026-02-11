public class CalculadoraHamming {

    public int calcularDistancia(DNA dna1, DNA dna2) throws Exception {
        if (dna1.getTamanho() != dna2.getTamanho()) {
            throw new Exception("As cadeias de DNA devem ter o mesmo tamanho!");
        }

        int distancia = 0;

        for (int i = 0; i < dna1.getTamanho(); i++) {
            if (dna1.getLetraEm(i) != dna2.getLetraEm(i)) {
                distancia++;
            }
        }

        return distancia;
    }

    public void exibirComparacao(DNA dna1, DNA dna2) throws Exception {
        if (dna1.getTamanho() != dna2.getTamanho()) {
            throw new Exception("As cadeias de DNA devem ter o mesmo tamanho!");
        }

        System.out.println(dna1.getCadeia());
        System.out.println(dna2.getCadeia());
        
        for (int i = 0; i < dna1.getTamanho(); i++) {
            if (dna1.getLetraEm(i) != dna2.getLetraEm(i)) {
                System.out.print("^");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
