public class DNA {
    private String cadeia;

    public DNA(String cadeia) {
        this.cadeia = cadeia.toUpperCase();
    }

    public String getCadeia() {
        return cadeia;
    }

    public int getTamanho() {
        return cadeia.length();
    }

    public char getLetraEm(int posicao) {
        return cadeia.charAt(posicao);
    }
}
